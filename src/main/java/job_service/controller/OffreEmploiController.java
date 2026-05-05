package job_service.controller;

import job_service.dto.request.OffreEmploiRequestDTO;
import job_service.dto.response.OffreEmploiResponseDTO;
import job_service.model.enums.StatutOffre;
import job_service.service.interfaces.IOffreEmploiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/offres")
@CrossOrigin(origins = "*")
public class OffreEmploiController {

    // ✅ SOLID D : dépend de l'interface, pas de l'implémentation
    private final IOffreEmploiService offreService;

    public OffreEmploiController(IOffreEmploiService offreService) {
        this.offreService = offreService;
    }

    @PostMapping
    public ResponseEntity<OffreEmploiResponseDTO> creerOffre(
            @RequestBody OffreEmploiRequestDTO dto) {
        return ResponseEntity.status(201).body(offreService.creerOffre(dto));
    }

    @GetMapping
    public ResponseEntity<List<OffreEmploiResponseDTO>> getAllOffres() {
        return ResponseEntity.ok(offreService.getAllOffres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OffreEmploiResponseDTO> getOffreById(@PathVariable Long id) {
        return ResponseEntity.ok(offreService.getOffreById(id));
    }

    @GetMapping(params = "statut")
    public ResponseEntity<List<OffreEmploiResponseDTO>> getOffresParStatut(
            @RequestParam StatutOffre statut) {
        return ResponseEntity.ok(offreService.getOffresParStatut(statut));
    }

    @GetMapping(params = "clientId")
    public ResponseEntity<List<OffreEmploiResponseDTO>> getOffresParClient(
            @RequestParam Long clientId) {
        return ResponseEntity.ok(offreService.getOffresParClient(clientId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OffreEmploiResponseDTO> modifierOffre(
            @PathVariable Long id,
            @RequestBody OffreEmploiRequestDTO dto) {
        return ResponseEntity.ok(offreService.modifierOffre(id, dto));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<OffreEmploiResponseDTO> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutOffre statut) {
        return ResponseEntity.ok(offreService.changerStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerOffre(@PathVariable Long id) {
        offreService.supprimerOffre(id);
        return ResponseEntity.noContent().build();
    }
}