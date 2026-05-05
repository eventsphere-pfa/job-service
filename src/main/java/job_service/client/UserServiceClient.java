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
     * Vérifie qu'un utilisateur existe dans user-service.
     * @param userId  id de l'utilisateur
     * @param bearerToken  header Authorization complet ("Bearer xxx")
     */
    public boolean userExists(Long userId, String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", bearerToken);
            ResponseEntity<Map> response = restTemplate.exchange(
                    userServiceUrl + "/internal/users/" + userId,
                    HttpMethod.GET, new HttpEntity<>(headers), Map.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Récupère les informations d'un utilisateur depuis user-service.
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> getUserById(Long userId, String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", bearerToken);
            ResponseEntity<Map> response = restTemplate.exchange(
                    userServiceUrl + "/internal/users/" + userId,
                    HttpMethod.GET, new HttpEntity<>(headers), Map.class);
            return response.getBody();
        } catch (Exception e) {
            return null;
        }
    }
}
