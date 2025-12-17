package com.smartcity.event_orchestrator.client;

import com.smartcity.airquality.generated.AirQuality;
import jakarta.xml.bind.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Slf4j
public class SoapClient {

    @Value("${services.air-quality.url}")
    private String SOAP_ENDPOINT;

    private final RestTemplate restTemplate;

    public SoapClient(RestTemplate restTemplate) throws JAXBException {
        this.restTemplate = restTemplate;
    }

    public AirQuality checkAirQuality(String zone) {
        log.info("📤 Calling Air Quality SOAP Service for zone: {}", zone);

        try {
            // Construct SOAP Request manually to ensure compatibility with JAX-WS Service
            // The JAX-WS service has @WebMethod(operationName = "GetAirQuality")
            // This usually mandates the element name to be "GetAirQuality" (PascalCase).

            String soapRequest = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                    "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                    "xmlns:ws=\"http://ws.air_quality_service.smartcity.com/\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                    "<ws:GetAirQuality>" +
                    "<arg0>" + zone + "</arg0>" +
                    "</ws:GetAirQuality>" +
                    "</soapenv:Body>" +
                    "</soapenv:Envelope>";

            log.info("SOAP Request: {}", soapRequest);

            // Send HTTP request
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_XML);
            HttpEntity<String> entity = new HttpEntity<>(soapRequest, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    SOAP_ENDPOINT,
                    HttpMethod.POST,
                    entity,
                    String.class);

            String responseBody = response.getBody();
            log.info("SOAP Response: {}", responseBody);

            if (responseBody != null && responseBody.contains("Fault")) {
                log.error("SOAP Fault detected in response: {}", responseBody);
                return null;
            }

            // Unmarshal response using robust extraction
            return parseAirQualityFromResponse(responseBody, zone);

        } catch (Exception e) {
            log.error("SOAP Error", e);
            return null;
        }
    }

    private AirQuality parseAirQualityFromResponse(String xml, String zone) {
        try {
            if (xml == null || xml.isEmpty())
                return null;

            AirQuality airQuality = new AirQuality();
            airQuality.setZone(zone);

            // Extract AQI
            // Matches <aqi>123</aqi> or <ns:aqi>123</ns:aqi>, Case Insensitive
            Pattern aqiPattern = Pattern.compile("<(?:\\w+:)?aqi>(\\d+)</(?:\\w+:)?aqi>", Pattern.CASE_INSENSITIVE);
            Matcher aqiMatcher = aqiPattern.matcher(xml);
            if (aqiMatcher.find()) {
                airQuality.setAqi(Integer.parseInt(aqiMatcher.group(1)));
            } else {
                log.warn("Could not find AQI in response. XML: {}", xml);
                return null; // Return null to indicate failure to get valid data
            }

            // Extract Level
            Pattern levelPattern = Pattern.compile("<(?:\\w+:)?qualityLevel>([^<]+)</(?:\\w+:)?qualityLevel>",
                    Pattern.CASE_INSENSITIVE);
            Matcher levelMatcher = levelPattern.matcher(xml);
            if (levelMatcher.find()) {
                airQuality.setQualityLevel(levelMatcher.group(1));
            } else {
                airQuality.setQualityLevel("UNKNOWN");
            }

            return airQuality;

        } catch (Exception e) {
            log.error("Error parsing Air Quality response manually", e);
            return null;
        }
    }
}