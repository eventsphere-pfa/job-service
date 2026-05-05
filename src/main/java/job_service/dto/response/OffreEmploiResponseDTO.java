package job_service.dto.response;

import java.time.LocalDateTime;

public class OffreEmploiResponseDTO {

    private Long id;
    private String titrePoste;
    private String description;
    private String competencesRequises;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String typeContrat;
    private Float salaire;
    private String ville;
    private String statut;
    private Long clientId;

    // Getters
    public Long getId() { return id; }
    public String getTitrePoste() { return titrePoste; }
    public String getDescription() { return description; }
    public String getCompetencesRequises() { return competencesRequises; }
    public LocalDateTime getDateDebut() { return dateDebut; }
    public LocalDateTime getDateFin() { return dateFin; }
    public String getTypeContrat() { return typeContrat; }
    public Float getSalaire() { return salaire; }
    public String getVille() { return ville; }
    public String getStatut() { return statut; }
    public Long getClientId() { return clientId; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitrePoste(String t) { this.titrePoste = t; }
    public void setDescription(String d) { this.description = d; }
    public void setCompetencesRequises(String c) { this.competencesRequises = c; }
    public void setDateDebut(LocalDateTime d) { this.dateDebut = d; }
    public void setDateFin(LocalDateTime d) { this.dateFin = d; }
    public void setTypeContrat(String t) { this.typeContrat = t; }
    public void setSalaire(Float s) { this.salaire = s; }
    public void setVille(String v) { this.ville = v; }
    public void setStatut(String s) { this.statut = s; }
    public void setClientId(Long c) { this.clientId = c; }
}
