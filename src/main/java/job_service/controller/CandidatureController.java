package job_service.controller;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.model.enums.StatutCandidature;
import job_service.service.interfaces.ICandidatureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidatures")
@CrossOrigin(origins = "*")
public class CandidatureController {

    private final ICandidatureService candidatureService;

    public CandidatureController(ICandidatureService candidatureService) {
        this.candidatureService = candidatureService;
    }

    @PostMapping
    public ResponseEntity<?> postuler(
            @RequestParam Long offreEmploiId,
            @RequestParam Long utilisateurSpecialId,
            @RequestParam String nomUtilisateur,
            @RequestParam MultipartFile cv) {
        try {
            CandidatureResponseDTO c = candidatureService.postuler(
                    offreEmploiId, utilisateurSpecialId, cv, nomUtilisateur);
            return ResponseEntity.status(201).body(c);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Erreur upload CV");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping(params = "utilisateurId")
    public ResponseEntity<List<CandidatureResponseDTO>> getMesCandidatures(
            @RequestParam Long utilisateurId) {
        return ResponseEntity.ok(candidatureService.getMesCandidatures(utilisateurId));
    }

    @GetMapping(params = "offreId")
    public ResponseEntity<List<CandidatureResponseDTO>> getCandidaturesParOffre(
            @RequestParam Long offreId) {
        return ResponseEntity.ok(candidatureService.getCandidaturesParOffre(offreId));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<CandidatureResponseDTO> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutCandidature statut) {
        return ResponseEntity.ok(candidatureService.changerStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> annulerCandidature(@PathVariable Long id) {
        candidatureService.annulerCandidature(id);
        return ResponseEntity.noContent().build();
    }
}