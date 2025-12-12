package com.smartcity.air_quality_service.config;

import com.smartcity.air_quality_service.ws.AirQualityService;
import jakarta.xml.ws.Endpoint;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebServiceConfig {

    @Value("${server.port:8084}")
    private String serverPort;

    @Bean
    public Endpoint airQualityEndpoint() {
        AirQualityService implementor = new AirQualityService();
        String address = "http://localhost:" + serverPort + "/ws/airquality";
        return Endpoint.publish(address, implementor);
    }
}
