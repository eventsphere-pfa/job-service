package job_service.model;

import jakarta.persistence.*;
import job_service.model.enums.TypeContrat;
import job_service.model.enums.StatutOffre;
import java.time.LocalDateTime;

@Entity
@Table(name = "offre_emploi")
public class OffreEmploi {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "offre_seq")
    @SequenceGenerator(name = "offre_seq", sequenceName = "offre_emploi_seq", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private String titrePoste;

    @Column(nullable = false, columnDefinition = "CLOB")
    private String description;

    private String competencesRequises;

    @Column(nullable = false)
    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;
    private LocalDateTime dateCloture;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeContrat typeContrat;

    private Float salaire;
    private String ville;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutOffre statut = StatutOffre.OUVERTE;

    @Column(nullable = false)
    private Long clientId;

    // ==============================
    // GETTERS
    // ==============================
    public Long getId() { return id; }
    public String getTitrePoste() { return titrePoste; }
    public String getDescription() { return description; }
    public String getCompetencesRequises() { return competencesRequises; }
    public LocalDateTime getDateDebut() { return dateDebut; }
    public LocalDateTime getDateFin() { return dateFin; }
    public LocalDateTime getDateCloture() { return dateCloture; }
    public TypeContrat getTypeContrat() { return typeContrat; }
    public Float getSalaire() { return salaire; }
    public String getVille() { return ville; }
    public StatutOffre getStatut() { return statut; }
    public Long getClientId() { return clientId; }

    // ==============================
    // SETTERS
    // ==============================
    public void setId(Long id) { this.id = id; }
    public void setTitrePoste(String titrePoste) { this.titrePoste = titrePoste; }
    public void setDescription(String description) { this.description = description; }
    public void setCompetencesRequises(String competencesRequises) { this.competencesRequises = competencesRequises; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    public void setDateCloture(LocalDateTime dateCloture) { this.dateCloture = dateCloture; }
    public void setTypeContrat(TypeContrat typeContrat) { this.typeContrat = typeContrat; }
    public void setSalaire(Float salaire) { this.salaire = salaire; }
    public void setVille(String ville) { this.ville = ville; }
    public void setStatut(StatutOffre statut) { this.statut = statut; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
}