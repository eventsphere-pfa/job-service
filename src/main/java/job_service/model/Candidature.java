package job_service.model;

import jakarta.persistence.*;
import job_service.model.enums.StatutCandidature;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidature")
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cand_seq")
    @SequenceGenerator(name = "cand_seq", sequenceName = "candidature_seq", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateCandidature = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutCandidature statut = StatutCandidature.EN_ATTENTE;

    private String cvJoint;

    @Column(nullable = false)
    private Long offreEmploiId;

    @Column(nullable = false)
    private Long utilisateurSpecialId;

    private String nomUtilisateur;

    // ==============================
    // GETTERS
    // ==============================
    public Long getId() { return id; }
    public LocalDateTime getDateCandidature() { return dateCandidature; }
    public StatutCandidature getStatut() { return statut; }
    public String getCvJoint() { return cvJoint; }
    public Long getOffreEmploiId() { return offreEmploiId; }
    public Long getUtilisateurSpecialId() { return utilisateurSpecialId; }
    public String getNomUtilisateur() { return nomUtilisateur; }

    // ==============================
    // SETTERS
    // ==============================
    public void setId(Long id) { this.id = id; }
    public void setDateCandidature(LocalDateTime dateCandidature) { this.dateCandidature = dateCandidature; }
    public void setStatut(StatutCandidature statut) { this.statut = statut; }
    public void setCvJoint(String cvJoint) { this.cvJoint = cvJoint; }
    public void setOffreEmploiId(Long offreEmploiId) { this.offreEmploiId = offreEmploiId; }
    public void setUtilisateurSpecialId(Long utilisateurSpecialId) { this.utilisateurSpecialId = utilisateurSpecialId; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }
}