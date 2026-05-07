package job_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Component
public class UserServiceClient {

    @Value("${user-service.url}")
    private String userServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Récupère les informations d'un utilisateur depuis user-service.
     * Returns the "data" map: { id, nomComplet, email, role, ... }
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> getUserById(Long userId, String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", bearerToken);
            ResponseEntity<Map> response = restTemplate.exchange(
                    userServiceUrl + "/users/internal/" + userId,
                    HttpMethod.GET, new HttpEntity<>(headers), Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Object data = response.getBody().get("data");
                if (data instanceof Map) return (Map<String, Object>) data;
            }
            return null;
        } catch (Exception e) {
            System.out.println("⚠️ UserServiceClient.getUserById failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Récupère uniquement le nom complet d'un utilisateur (null-safe).
     */
    public String getNomUtilisateur(Long userId, String bearerToken) {
        Map<String, Object> user = getUserById(userId, bearerToken);
        if (user == null) return null;
        Object nom = user.get("nomComplet");
        return nom != null ? nom.toString() : null;
    }
}
