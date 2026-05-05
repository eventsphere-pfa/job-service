package job_service.service;

import job_service.dto.request.OffreEmploiRequestDTO;
import job_service.dto.response.OffreEmploiResponseDTO;
import job_service.mapper.OffreEmploiMapper;
import job_service.model.OffreEmploi;
import job_service.model.enums.StatutOffre;
import job_service.repository.OffreEmploiRepository;
import job_service.service.interfaces.IOffreEmploiService;
import org.springframework.stereotype.Service;
import java.util.List;

// ✅ SOLID S : gère uniquement la logique des offres
// ✅ SOLID D : implémente l'interface IOffreEmploiService
@Service
public class OffreEmploiServiceImpl implements IOffreEmploiService {

    private final OffreEmploiRepository offreRepository;
    private final OffreEmploiMapper offreMapper;

    public OffreEmploiServiceImpl(OffreEmploiRepository offreRepository,
                                  OffreEmploiMapper offreMapper) {
        this.offreRepository = offreRepository;
        this.offreMapper = offreMapper;
    }

    @Override
    public OffreEmploiResponseDTO creerOffre(OffreEmploiRequestDTO dto) {
        OffreEmploi offre = offreMapper.toEntity(dto);
        return offreMapper.toResponseDTO(offreRepository.save(offre));
    }

    @Override
    public List<OffreEmploiResponseDTO> getAllOffres() {
        return offreMapper.toResponseDTOList(offreRepository.findAll());
    }

    @Override
    public List<OffreEmploiResponseDTO> getOffresParStatut(StatutOffre statut) {
        return offreMapper.toResponseDTOList(offreRepository.findByStatut(statut));
    }

    @Override
    public List<OffreEmploiResponseDTO> getOffresParClient(Long clientId) {
        return offreMapper.toResponseDTOList(offreRepository.findByClientId(clientId));
    }

    @Override
    public OffreEmploiResponseDTO getOffreById(Long id) {
        OffreEmploi offre = offreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offre introuvable avec id : " + id));
        return offreMapper.toResponseDTO(offre);
    }

    @Override
    public OffreEmploiResponseDTO modifierOffre(Long id, OffreEmploiRequestDTO dto) {
        OffreEmploi offre = offreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offre introuvable avec id : " + id));
        offre.setTitrePoste(dto.getTitrePoste());
        offre.setDescription(dto.getDescription());
        offre.setCompetencesRequises(dto.getCompetencesRequises());
        offre.setDateDebut(dto.getDateDebut());
        offre.setDateFin(dto.getDateFin());
        offre.setTypeContrat(dto.getTypeContrat());
        offre.setSalaire(dto.getSalaire());
        offre.setVille(dto.getVille());
        return offreMapper.toResponseDTO(offreRepository.save(offre));
    }

    @Override
    public OffreEmploiResponseDTO changerStatut(Long id, StatutOffre statut) {
        OffreEmploi offre = offreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offre introuvable avec id : " + id));
        offre.setStatut(statut);
        return offreMapper.toResponseDTO(offreRepository.save(offre));
    }

    @Override
    public void supprimerOffre(Long id) {
        offreRepository.deleteById(id);
    }
}