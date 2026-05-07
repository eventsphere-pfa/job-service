package job_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class MessagesServiceClient {

    @Value("${messages-service.url}")
    private String messagesServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Creates a conversation between two users (or reuses existing one).
     * Returns the conversation ID, or null on failure.
     */
    public Long creerConversation(Long utilisateur1Id, Long utilisateur2Id,
                                  String offreTitre, String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", bearerToken);

            Map<String, Object> body = Map.of(
                    "utilisateur1Id", utilisateur1Id,
                    "utilisateur2Id", utilisateur2Id,
                    "offreTitre", offreTitre
            );

            ResponseEntity<Map> response = restTemplate.exchange(
                    messagesServiceUrl + "/api/conversation",
                    HttpMethod.POST,
                    new HttpEntity<>(body, headers),
                    Map.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Object id = response.getBody().get("id");
                if (id instanceof Number) return ((Number) id).longValue();
            }
        } catch (Exception e) {
            System.out.println("⚠️ MessagesService - creerConversation failed: " + e.getMessage());
        }
        return null;
    }

    /**
     * Sends a message in a conversation.
     * The sender is determined by the JWT (bearerToken).
     */
    public void envoyerMessage(Long destinataireId, Long conversationId,
                               String contenu, String bearerToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", bearerToken);

            Map<String, Object> body = Map.of(
                    "destinataireId", destinataireId,
                    "conversationId", conversationId,
                    "contenu", contenu,
                    "type", "TEXTE"
            );

            restTemplate.exchange(
                    messagesServiceUrl + "/api/message",
                    HttpMethod.POST,
                    new HttpEntity<>(body, headers),
                    Map.class
            );
        } catch (Exception e) {
            System.out.println("⚠️ MessagesService - envoyerMessage failed: " + e.getMessage());
        }
    }
}
