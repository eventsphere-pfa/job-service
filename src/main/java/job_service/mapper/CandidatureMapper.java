package job_service.mapper;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.model.Candidature;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CandidatureMapper {

    public CandidatureResponseDTO toResponseDTO(Candidature candidature) {
        CandidatureResponseDTO dto = new CandidatureResponseDTO();
        dto.setId(candidature.getId());
        dto.setDateCandidature(candidature.getDateCandidature());
        dto.setStatut(candidature.getStatut().toString());
        dto.setCvJoint(candidature.getCvJoint());
        dto.setOffreEmploiId(candidature.getOffreEmploiId());
        dto.setUtilisateurSpecialId(candidature.getUtilisateurSpecialId());
        dto.setNomCandidat(candidature.getNomUtilisateur());
        return dto;
    }

    public List<CandidatureResponseDTO> toResponseDTOList(List<Candidature> candidatures) {
        return candidatures.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}