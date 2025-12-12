package com.smartcity.air_quality_service.model;

import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@XmlRootElement
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AirQuality", propOrder = {
        "zone",
        "aqi",
        "qualityLevel",
        "pm25",
        "no2",
        "timestamp"
})
public class AirQuality {

    private String zone;
    private int aqi;
    private String qualityLevel;
    private double pm25;
    private double no2;

    @XmlElement(name = "timestamp")
    private Date timestamp;
}
