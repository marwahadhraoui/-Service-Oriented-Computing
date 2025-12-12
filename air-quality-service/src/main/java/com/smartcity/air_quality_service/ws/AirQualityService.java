package com.smartcity.air_quality_service.ws;



import com.smartcity.air_quality_service.model.AirQuality;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "AirQualityService")
public class AirQualityService {

    @WebMethod(operationName = "GetAirQuality")
    public AirQuality getAirQuality(String zone) {
        // Simulation de données
        return new AirQuality(zone, 65, "MODERATE", 25.5, 18.3, new Date());
    }

    @WebMethod(operationName = "GetAQI")
    public int getAQI(String zone) {
        // Retourne l'indice AQI pour une zone
        switch(zone.toLowerCase()) {
            case "centre ville": return 45;
            case "nord": return 68;
            case "sud": return 35;
            case "est": return 120;
            case "ouest": return 85;
            default: return 50;
        }
    }

    @WebMethod(operationName = "GetAllZonesQuality")
    public List<AirQuality> getAllZonesQuality() {
        // Retourne toutes les zones avec leur qualité d'air
        return Arrays.asList(
                new AirQuality("Centre Ville", 45, "BON", 12.5, 18.0, new Date()),
                new AirQuality("Nord", 68, "MOYEN", 25.0, 35.0, new Date()),
                new AirQuality("Sud", 35, "BON", 8.0, 12.0, new Date()),
                new AirQuality("Est", 120, "MAUVAIS", 55.0, 75.0, new Date()),
                new AirQuality("Ouest", 85, "MOYEN", 35.0, 45.0, new Date())
        );
    }

    @WebMethod(operationName = "CompareZones")
    public String compareZones(String zone1, String zone2) {
        int aqi1 = getAQI(zone1);
        int aqi2 = getAQI(zone2);

        if (aqi1 < aqi2) {
            return zone1 + " a une meilleure qualité d'air (AQI: " + aqi1 + ") que " + zone2 + " (AQI: " + aqi2 + ")";
        } else if (aqi1 > aqi2) {
            return zone2 + " a une meilleure qualité d'air (AQI: " + aqi2 + ") que " + zone1 + " (AQI: " + aqi1 + ")";
        } else {
            return "Les deux zones ont la même qualité d'air (AQI: " + aqi1 + ")";
        }
    }
}