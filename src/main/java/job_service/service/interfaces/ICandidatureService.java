package job_service.service.interfaces;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.model.enums.StatutCandidature;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface ICandidatureService {
    CandidatureResponseDTO postuler(Long offreEmploiId,
                                    Long utilisateurSpecialId,
                                    MultipartFile cvFile,
                                    String nomUtilisateur,
                                    String bearerToken) throws IOException;
    List<CandidatureResponseDTO> getMesCandidatures(Long utilisateurSpecialId);
    List<CandidatureResponseDTO> getCandidaturesParOffre(Long offreEmploiId, String bearerToken);
    CandidatureResponseDTO changerStatut(Long id, StatutCandidature statut, String bearerToken);
    void annulerCandidature(Long id);
    Resource getCvResource(Long candidatureId);
}