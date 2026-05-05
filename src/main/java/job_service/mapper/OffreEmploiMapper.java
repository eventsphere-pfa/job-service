package job_service.mapper;

import job_service.dto.request.OffreEmploiRequestDTO;
import job_service.dto.response.OffreEmploiResponseDTO;
import job_service.model.OffreEmploi;
import job_service.model.enums.StatutOffre;
import org.springframework.stereotype.Component;

// ✅ SOLID S : cette classe a UN SEUL rôle = convertir OffreEmploi ↔ DTO
@Component
public class OffreEmploiMapper {

    // DTO Request → Entité
    public OffreEmploi toEntity(OffreEmploiRequestDTO dto) {
        OffreEmploi offre = new OffreEmploi();
        offre.setTitrePoste(dto.getTitrePoste());
        offre.setDescription(dto.getDescription());
        offre.setCompetencesRequises(dto.getCompetencesRequises());
        offre.setDateDebut(dto.getDateDebut());
        offre.setDateFin(dto.getDateFin());
        offre.setDateCloture(dto.getDateCloture());
        offre.setTypeContrat(dto.getTypeContrat());
        offre.setSalaire(dto.getSalaire());
        offre.setVille(dto.getVille());
        offre.setClientId(dto.getClientId());
        offre.setStatut(StatutOffre.OUVERTE);
        return offre;
    }

    // Entité → DTO Response
    public OffreEmploiResponseDTO toResponseDTO(OffreEmploi offre) {
        OffreEmploiResponseDTO dto = new OffreEmploiResponseDTO();
        dto.setId(offre.getId());
        dto.setTitrePoste(offre.getTitrePoste());
        dto.setDescription(offre.getDescription());
        dto.setCompetencesRequises(offre.getCompetencesRequises());
        dto.setDateDebut(offre.getDateDebut());
        dto.setDateFin(offre.getDateFin());
        dto.setTypeContrat(offre.getTypeContrat().toString());
        dto.setSalaire(offre.getSalaire());
        dto.setVille(offre.getVille());
        dto.setStatut(offre.getStatut().toString());
        dto.setClientId(offre.getClientId());
        return dto;
    }

    // Liste Entités → Liste DTOs
    public java.util.List<OffreEmploiResponseDTO> toResponseDTOList(
            java.util.List<OffreEmploi> offres) {
        return offres.stream()
                .map(this::toResponseDTO)
                .collect(java.util.stream.Collectors.toList());
    }
}
