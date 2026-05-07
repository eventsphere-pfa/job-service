package job_service.service;

import job_service.client.MessagesServiceClient;
import job_service.client.UserServiceClient;
import job_service.dto.response.CandidatureResponseDTO;
import job_service.mapper.CandidatureMapper;
import job_service.model.Candidature;
import job_service.model.OffreEmploi;
import job_service.model.enums.StatutCandidature;
import job_service.repository.CandidatureRepository;
import job_service.repository.OffreEmploiRepository;
import job_service.service.interfaces.ICandidatureService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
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
    private final OffreEmploiRepository offreEmploiRepository;
    private final CandidatureMapper candidatureMapper;
    private final MessagesServiceClient messagesServiceClient;
    private final UserServiceClient userServiceClient;
    private final String CV_UPLOAD_DIR = "uploads/cvs/";

    public CandidatureServiceImpl(CandidatureRepository candidatureRepository,
                                  OffreEmploiRepository offreEmploiRepository,
                                  CandidatureMapper candidatureMapper,
                                  MessagesServiceClient messagesServiceClient,
                                  UserServiceClient userServiceClient) {
        this.candidatureRepository = candidatureRepository;
        this.offreEmploiRepository = offreEmploiRepository;
        this.candidatureMapper = candidatureMapper;
        this.messagesServiceClient = messagesServiceClient;
        this.userServiceClient = userServiceClient;
    }

    @Override
    public CandidatureResponseDTO postuler(Long offreEmploiId,
                                           Long utilisateurSpecialId,
                                           MultipartFile cvFile,
                                           String nomUtilisateur,
                                           String bearerToken) throws IOException {
        if (candidatureRepository.existsByOffreEmploiIdAndUtilisateurSpecialId(
                offreEmploiId, utilisateurSpecialId)) {
            throw new RuntimeException("Vous avez déjà postulé à cette offre !");
        }

        String cheminCv = sauvegarderCv(cvFile, nomUtilisateur);

        Candidature candidature = new Candidature();
        candidature.setOffreEmploiId(offreEmploiId);
        candidature.setUtilisateurSpecialId(utilisateurSpecialId);
        candidature.setNomUtilisateur(nomUtilisateur);
        candidature.setDateCandidature(LocalDateTime.now());
        candidature.setStatut(StatutCandidature.EN_ATTENTE);
        candidature.setCvJoint(cheminCv);

        CandidatureResponseDTO result = candidatureMapper.toResponseDTO(
                candidatureRepository.save(candidature));

        // Notify recruiter via MessagesService (fire-and-forget, non-blocking)
        notifierRecruteurPostulation(offreEmploiId, utilisateurSpecialId, bearerToken);

        return result;
    }

    /**
     * After a candidate applies, auto-send a message to the recruiter.
     */
    private void notifierRecruteurPostulation(Long offreEmploiId, Long candidatId,
                                              String bearerToken) {
        try {
            OffreEmploi offre = offreEmploiRepository.findById(offreEmploiId).orElse(null);
            if (offre == null || bearerToken == null) return;

            Long recruteurId = offre.getClientId();

            // Create conversation between candidate (sender) and recruiter
            Long conversationId = messagesServiceClient.creerConversation(
                    candidatId, recruteurId, offre.getTitrePoste(), bearerToken);

            if (conversationId != null) {
                // Send message as candidate (JWT identifies the sender)
                messagesServiceClient.envoyerMessage(
                        recruteurId,
                        conversationId,
                        "Bonjour, j'ai postulé à votre offre « " + offre.getTitrePoste() + " ».",
                        bearerToken
                );
            }
        } catch (Exception e) {
            System.out.println("⚠️ Notification postuler failed (non-critical): " + e.getMessage());
        }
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
    public List<CandidatureResponseDTO> getCandidaturesParOffre(Long offreEmploiId, String bearerToken) {
        List<CandidatureResponseDTO> list = candidatureMapper.toResponseDTOList(
                candidatureRepository.findByOffreEmploiId(offreEmploiId));
        // Enrich with real candidate names (fallback for old rows without nomUtilisateur)
        if (bearerToken != null) {
            list.forEach(dto -> {
                if (dto.getNomCandidat() == null || dto.getNomCandidat().isBlank()) {
                    String nom = userServiceClient.getNomUtilisateur(dto.getUtilisateurSpecialId(), bearerToken);
                    if (nom != null) dto.setNomCandidat(nom);
                }
            });
        }
        return list;
    }

    @Override
    public CandidatureResponseDTO changerStatut(Long id, StatutCandidature statut,
                                                String bearerToken) {
        Candidature candidature = candidatureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidature introuvable !"));
        candidature.setStatut(statut);
        CandidatureResponseDTO result = candidatureMapper.toResponseDTO(
                candidatureRepository.save(candidature));

        // Notify candidate of decision (only for final decisions)
        if (statut == StatutCandidature.ACCEPTEE || statut == StatutCandidature.REFUSEE) {
            notifierCandidatDecision(candidature, statut, bearerToken);
        }

        return result;
    }

    /**
     * After recruiter makes a decision, auto-send a message to the candidate.
     */
    private void notifierCandidatDecision(Candidature candidature, StatutCandidature statut,
                                          String bearerToken) {
        try {
            OffreEmploi offre = offreEmploiRepository
                    .findById(candidature.getOffreEmploiId()).orElse(null);
            if (offre == null || bearerToken == null) return;

            Long recruteurId = offre.getClientId();
            Long candidatId  = candidature.getUtilisateurSpecialId();

            // Create/reuse conversation between recruiter (sender) and candidate
            Long conversationId = messagesServiceClient.creerConversation(
                    recruteurId, candidatId, offre.getTitrePoste(), bearerToken);

            if (conversationId != null) {
                String message = statut == StatutCandidature.ACCEPTEE
                        ? "Félicitations ! Votre candidature pour « " + offre.getTitrePoste()
                          + " » a été acceptée. Nous vous contacterons prochainement."
                        : "Nous avons bien examiné votre candidature pour « " + offre.getTitrePoste()
                          + " », mais nous ne pouvons pas y donner suite. Merci de votre intérêt.";

                messagesServiceClient.envoyerMessage(candidatId, conversationId,
                        message, bearerToken);
            }
        } catch (Exception e) {
            System.out.println("⚠️ Notification changerStatut failed (non-critical): " + e.getMessage());
        }
    }

    @Override
    public Resource getCvResource(Long candidatureId) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new RuntimeException("Candidature introuvable !"));
        if (candidature.getCvJoint() == null)
            throw new RuntimeException("Aucun CV joint à cette candidature.");
        Path path = Paths.get(candidature.getCvJoint());
        Resource resource = new FileSystemResource(path);
        if (!resource.exists())
            throw new RuntimeException("Fichier CV introuvable sur le serveur.");
        return resource;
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
