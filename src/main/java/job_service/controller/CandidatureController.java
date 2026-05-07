package job_service.controller;

import job_service.dto.response.CandidatureResponseDTO;
import job_service.model.enums.StatutCandidature;
import job_service.service.interfaces.ICandidatureService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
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
            @RequestParam MultipartFile cv,
            HttpServletRequest request) {
        try {
            String bearerToken = request.getHeader("Authorization");
            CandidatureResponseDTO c = candidatureService.postuler(
                    offreEmploiId, utilisateurSpecialId, cv, nomUtilisateur, bearerToken);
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
            @RequestParam Long offreId,
            HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        return ResponseEntity.ok(candidatureService.getCandidaturesParOffre(offreId, bearerToken));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<CandidatureResponseDTO> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutCandidature statut,
            HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        return ResponseEntity.ok(candidatureService.changerStatut(id, statut, bearerToken));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> annulerCandidature(@PathVariable Long id) {
        candidatureService.annulerCandidature(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/v1/candidatures/{id}/cv?inline=true  → view in browser
    // GET /api/v1/candidatures/{id}/cv?inline=false → download
    @GetMapping("/{id}/cv")
    public ResponseEntity<Resource> getCv(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean inline) {
        try {
            Resource resource = candidatureService.getCvResource(id);
            String disposition = (inline ? "inline" : "attachment")
                    + "; filename=\"" + resource.getFilename() + "\"";
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION, disposition)
                    .body(resource);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
