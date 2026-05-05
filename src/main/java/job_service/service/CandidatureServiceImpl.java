package job_service.service;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.mapper.CandidatureMapper;
import job_service.model.Candidature;
import job_service.model.enums.StatutCandidature;
import job_service.repository.CandidatureRepository;
import job_service.service.interfaces.ICandidatureService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CandidatureServiceImpl implements ICandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final CandidatureMapper candidatureMapper;
    private final String CV_UPLOAD_DIR = "uploads/cvs/";

    public CandidatureServiceImpl(CandidatureRepository candidatureRepository,
                                  CandidatureMapper candidatureMapper) {
        this.candidatureRepository = candidatureRepository;
        this.candidatureMapper = candidatureMapper;
    }

    @Override
    public CandidatureResponseDTO postuler(Long offreEmploiId,
                                           Long utilisateurSpecialId,
                                           MultipartFile cvFile,
                                           String nomUtilisateur) throws IOException {
        if (candidatureRepository.existsByOffreEmploiIdAndUtilisateurSpecialId(
                offreEmploiId, utilisateurSpecialId)) {
            throw new RuntimeException("Vous avez déjà postulé à cette offre !");
        }

        String cheminCv = sauvegarderCv(cvFile, nomUtilisateur);

        Candidature candidature = new Candidature();
        candidature.setOffreEmploiId(offreEmploiId);
        candidature.setUtilisateurSpecialId(utilisateurSpecialId);
        candidature.setDateCandidature(LocalDateTime.now());
        candidature.setStatut(StatutCandidature.EN_ATTENTE);
        candidature.setCvJoint(cheminCv);

        return candidatureMapper.toResponseDTO(candidatureRepository.save(candidature));
    }

    private String sauvegarderCv(MultipartFile fichier, String nomUtilisateur) throws IOException {
        if (!fichier.getContentType().equals("application/pdf")) {
            throw new RuntimeException("Seulement les fichiers PDF sont acceptés !");
        }
        if (fichier.getSize() > 5 * 1024 * 1024) {
            throw new RuntimeException("Fichier trop grand ! Maximum 5MB.");
        }

        Path dossier = Paths.get(CV_UPLOAD_DIR);
        if (!Files.exists(dossier)) {
            Files.createDirectories(dossier);
        }

        String dateHeure = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String nomNettoye = nomUtilisateur.trim()
                .replaceAll("\\s+", "_")
                .replaceAll("[^a-zA-Z0-9_]", "")
                .toLowerCase();

        String nomFichier = dateHeure + "_" + nomNettoye + ".pdf";
        Path cheminFichier = dossier.resolve(nomFichier);
        Files.copy(fichier.getInputStream(), cheminFichier);

        return CV_UPLOAD_DIR + nomFichier;
    }

    @Override
    public List<CandidatureResponseDTO> getMesCandidatures(Long utilisateurSpecialId) {
        return candidatureMapper.toResponseDTOList(
                candidatureRepository.findByUtilisateurSpecialId(utilisateurSpecialId));
    }

    @Override
    public List<CandidatureResponseDTO> getCandidaturesParOffre(Long offreEmploiId) {
        return candidatureMapper.toResponseDTOList(
                candidatureRepository.findByOffreEmploiId(offreEmploiId));
    }

    @Override
    public CandidatureResponseDTO changerStatut(Long id, StatutCandidature statut) {
        Candidature candidature = candidatureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidature introuvable !"));
        candidature.setStatut(statut);
        return candidatureMapper.toResponseDTO(candidatureRepository.save(candidature));
    }

    @Override
    public void annulerCandidature(Long id) {
        Candidature candidature = candidatureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidature introuvable !"));
        if (candidature.getCvJoint() != null) {
            try {
                Files.deleteIfExists(Paths.get(candidature.getCvJoint()));
            } catch (IOException e) {
                System.out.println("⚠️ CV introuvable : " + e.getMessage());
            }
        }
        candidatureRepository.deleteById(id);
    }
}