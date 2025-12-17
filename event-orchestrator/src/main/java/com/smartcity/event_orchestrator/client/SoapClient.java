package com.smartcity.event_orchestrator.client;

import com.smartcity.airquality.generated.AirQuality;
import com.smartcity.airquality.generated.GetAirQuality;
import com.smartcity.airquality.generated.GetAirQualityResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;

@Component
@Slf4j
public class SoapClient {

    @Value("${services.air-quality.url}")
    private String SOAP_ENDPOINT;

    private final WebServiceTemplate webServiceTemplate;

    public SoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    public AirQuality checkAirQuality(String zone) {
        log.info("📤 Calling Air Quality SOAP Service (Automatic - Fixed Contract) for zone: {}", zone);

        try {
            // New Request Object based on updated XSD
            GetAirQuality request = new GetAirQuality();
            request.setArg0(zone);

            // Send request using JAXB
            // The response is now a wrapper GetAirQualityResponse
            GetAirQualityResponse responseWrapper = (GetAirQualityResponse) webServiceTemplate
                    .marshalSendAndReceive(SOAP_ENDPOINT, request);

            if (responseWrapper != null && responseWrapper.getReturn() != null) {
                return responseWrapper.getReturn();
            } else {
                log.error("Received null response from SOAP service");
                return null;
            }

        } catch (Exception e) {
            log.error("SOAP Error (Automatic)", e);
            return null;
        }
    }
}