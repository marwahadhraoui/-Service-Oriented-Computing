
package com.smartcity.air_quality_service.ws;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AirQuality complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="AirQuality">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="zone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="aqi" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="qualityLevel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="pm25" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="no2" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="timestamp" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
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

    protected String zone;
    protected int aqi;
    protected String qualityLevel;
    protected double pm25;
    protected double no2;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar timestamp;

    /**
     * Gets the value of the zone property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZone() {
        return zone;
    }

    /**
     * Sets the value of the zone property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZone(String value) {
        this.zone = value;
    }

    /**
     * Gets the value of the aqi property.
     * 
     */
    public int getAqi() {
        return aqi;
    }

    /**
     * Sets the value of the aqi property.
     * 
     */
    public void setAqi(int value) {
        this.aqi = value;
    }

    /**
     * Gets the value of the qualityLevel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQualityLevel() {
        return qualityLevel;
    }

    /**
     * Sets the value of the qualityLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQualityLevel(String value) {
        this.qualityLevel = value;
    }

    /**
     * Gets the value of the pm25 property.
     * 
     */
    public double getPm25() {
        return pm25;
    }

    /**
     * Sets the value of the pm25 property.
     * 
     */
    public void setPm25(double value) {
        this.pm25 = value;
    }

    /**
     * Gets the value of the no2 property.
     * 
     */
    public double getNo2() {
        return no2;
    }

    /**
     * Sets the value of the no2 property.
     * 
     */
    public void setNo2(double value) {
        this.no2 = value;
    }

    /**
     * Gets the value of the timestamp property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTimestamp() {
        return timestamp;
    }

    /**
     * Sets the value of the timestamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTimestamp(XMLGregorianCalendar value) {
        this.timestamp = value;
    }

}
