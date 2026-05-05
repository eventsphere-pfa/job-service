package job_service.repository;

import job_service.model.OffreEmploi;
import job_service.model.enums.StatutOffre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OffreEmploiRepository extends JpaRepository<OffreEmploi, Long> {

    // Trouver toutes les offres par statut
    List<OffreEmploi> findByStatut(StatutOffre statut);

    // Trouver toutes les offres d'un client
    List<OffreEmploi> findByClientId(Long clientId);

    // Trouver les offres par ville
    List<OffreEmploi> findByVille(String ville);
}