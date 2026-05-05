package job_service.dto.request;

public class CandidatureRequestDTO {

    private Long offreEmploiId;
    private Long utilisateurSpecialId;
    private String nomUtilisateur;

    // Getters
    public Long getOffreEmploiId() { return offreEmploiId; }
    public Long getUtilisateurSpecialId() { return utilisateurSpecialId; }
    public String getNomUtilisateur() { return nomUtilisateur; }

    // Setters
    public void setOffreEmploiId(Long o) { this.offreEmploiId = o; }
    public void setUtilisateurSpecialId(Long u) { this.utilisateurSpecialId = u; }
    public void setNomUtilisateur(String n) { this.nomUtilisateur = n; }
}
