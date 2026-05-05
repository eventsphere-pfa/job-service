package job_service.service.interfaces;

import job_service.dto.request.OffreEmploiRequestDTO;
import job_service.dto.response.OffreEmploiResponseDTO;
import job_service.model.enums.StatutOffre;
import java.util.List;

// ✅ SOLID I : interface spécifique pour OffreEmploi
// ✅ SOLID D : le controller dépend de cette interface, pas de l'implémentation
public interface IOffreEmploiService {
    OffreEmploiResponseDTO creerOffre(OffreEmploiRequestDTO dto);
    List<OffreEmploiResponseDTO> getAllOffres();
    List<OffreEmploiResponseDTO> getOffresParStatut(StatutOffre statut);
    List<OffreEmploiResponseDTO> getOffresParClient(Long clientId);
    OffreEmploiResponseDTO getOffreById(Long id);
    OffreEmploiResponseDTO modifierOffre(Long id, OffreEmploiRequestDTO dto);
    OffreEmploiResponseDTO changerStatut(Long id, StatutOffre statut);
    void supprimerOffre(Long id);
}