package job_service.dto.request;

import java.time.LocalDateTime;
import job_service.model.enums.TypeContrat;

public class OffreEmploiRequestDTO {

    private String titrePoste;
    private String description;
    private String competencesRequises;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private LocalDateTime dateCloture;
    private TypeContrat typeContrat;
    private Float salaire;
    private String ville;
    private Long clientId;

    // Getters
    public String getTitrePoste() { return titrePoste; }
    public String getDescription() { return description; }
    public String getCompetencesRequises() { return competencesRequises; }
    public LocalDateTime getDateDebut() { return dateDebut; }
    public LocalDateTime getDateFin() { return dateFin; }
    public LocalDateTime getDateCloture() { return dateCloture; }
    public TypeContrat getTypeContrat() { return typeContrat; }
    public Float getSalaire() { return salaire; }
    public String getVille() { return ville; }
    public Long getClientId() { return clientId; }

    // Setters
    public void setTitrePoste(String titrePoste) { this.titrePoste = titrePoste; }
    public void setDescription(String description) { this.description = description; }
    public void setCompetencesRequises(String c) { this.competencesRequises = c; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    public void setDateCloture(LocalDateTime dateCloture) { this.dateCloture = dateCloture; }
    public void setTypeContrat(TypeContrat typeContrat) { this.typeContrat = typeContrat; }
    public void setSalaire(Float salaire) { this.salaire = salaire; }
    public void setVille(String ville) { this.ville = ville; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
}
