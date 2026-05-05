package job_service.repository;

import job_service.model.Candidature;
import job_service.model.enums.StatutCandidature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidatureRepository extends JpaRepository<Candidature, Long> {

    // Toutes les candidatures d'un utilisateur spécial
    List<Candidature> findByUtilisateurSpecialId(Long utilisateurSpecialId);

    // Toutes les candidatures pour une offre
    List<Candidature> findByOffreEmploiId(Long offreEmploiId);

    // Candidatures par statut
    List<Candidature> findByStatut(StatutCandidature statut);

    // Vérifier si un utilisateur a déjà postulé
    boolean existsByOffreEmploiIdAndUtilisateurSpecialId(
            Long offreEmploiId,
            Long utilisateurSpecialId
    );
}