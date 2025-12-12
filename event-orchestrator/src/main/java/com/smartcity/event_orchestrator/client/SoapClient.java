package com.smartcity.event_orchestrator.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component("soapClient")
@Slf4j
public class SoapClient {

    private final RestTemplate restTemplate;
    private final String SOAP_ENDPOINT = "http://127.0.0.1:8084/ws/airquality";

    public SoapClient() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Vérifie la qualité de l'air pour une zone donnée
     */
    public String checkAirQuality(String zone) {
        log.info("📤 Appel SOAP pour la zone: {}", zone);

        try {
            // Construction du message SOAP avec le bon format
            String soapRequest = buildSoapRequest(zone);
            log.debug("Requête SOAP:\n{}", soapRequest);

            // Headers pour SOAP
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_XML);
            headers.set("SOAPAction", "\"\""); // Action vide ou avec l'URI complète

            // Création de la requête HTTP
            HttpEntity<String> request = new HttpEntity<>(soapRequest, headers);

            // Envoi de la requête
            ResponseEntity<String> response = restTemplate.exchange(
                    SOAP_ENDPOINT,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            String responseBody = response.getBody();
            log.info("✅ Réponse SOAP reçue ({} caractères)", responseBody.length());
            log.debug("Réponse SOAP:\n{}", responseBody);

            return responseBody;

        } catch (Exception e) {
            log.error("❌ Erreur lors de l'appel SOAP", e);
            return "Erreur SOAP: " + e.getMessage();
        }
    }

    /**
     * Construction de la requête SOAP avec le bon format
     */
    private String buildSoapRequest(String zone) {
        return String.format("""
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                             xmlns:ws="http://ws.air_quality_service.smartcity.com/">
                <soapenv:Header/>
                <soapenv:Body>
                    <ws:GetAirQuality>
                        <arg0>%s</arg0>
                    </ws:GetAirQuality>
                </soapenv:Body>
            </soapenv:Envelope>
            """, zone);
    }
}