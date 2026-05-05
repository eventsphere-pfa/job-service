package job_service.service.interfaces;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.model.enums.StatutCandidature;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface ICandidatureService {
    CandidatureResponseDTO postuler(Long offreEmploiId,
                                    Long utilisateurSpecialId,
                                    MultipartFile cvFile,
                                    String nomUtilisateur) throws IOException;
    List<CandidatureResponseDTO> getMesCandidatures(Long utilisateurSpecialId);
    List<CandidatureResponseDTO> getCandidaturesParOffre(Long offreEmploiId);
    CandidatureResponseDTO changerStatut(Long id, StatutCandidature statut);
    void annulerCandidature(Long id);
}