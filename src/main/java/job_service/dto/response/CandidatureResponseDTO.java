package job_service.dto.response;

import java.time.LocalDateTime;

public class CandidatureResponseDTO {

    private Long id;
    private LocalDateTime dateCandidature;
    private String statut;
    private String cvJoint;
    private Long offreEmploiId;
    private Long utilisateurSpecialId;
    private String nomCandidat;

    // Getters
    public Long getId() { return id; }
    public LocalDateTime getDateCandidature() { return dateCandidature; }
    public String getStatut() { return statut; }
    public String getCvJoint() { return cvJoint; }
    public Long getOffreEmploiId() { return offreEmploiId; }
    public Long getUtilisateurSpecialId() { return utilisateurSpecialId; }
    public String getNomCandidat() { return nomCandidat; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setDateCandidature(LocalDateTime d) { this.dateCandidature = d; }
    public void setStatut(String s) { this.statut = s; }
    public void setCvJoint(String c) { this.cvJoint = c; }
    public void setOffreEmploiId(Long o) { this.offreEmploiId = o; }
    public void setUtilisateurSpecialId(Long u) { this.utilisateurSpecialId = u; }
    public void setNomCandidat(String n) { this.nomCandidat = n; }
}
