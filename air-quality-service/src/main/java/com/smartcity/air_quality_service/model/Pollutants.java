package com.smartcity.air_quality_service.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class Pollutants {

    protected double pm25;
    protected double pm10;
    protected double no2;
    protected double o3;
    protected double co;

    // Getters and Setters
    public double getPm25() { return pm25; }
    public void setPm25(double value) { this.pm25 = value; }

    public double getPm10() { return pm10; }
    public void setPm10(double value) { this.pm10 = value; }

    public double getNo2() { return no2; }
    public void setNo2(double value) { this.no2 = value; }

    public double getO3() { return o3; }
    public void setO3(double value) { this.o3 = value; }

    public double getCo() { return co; }
    public void setCo(double value) { this.co = value; }
}