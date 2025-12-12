
package com.smartcity.air_quality_service.ws;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.smartcity.air_quality_service.ws package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _CompareZones_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "CompareZones");
    private final static QName _CompareZonesResponse_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "CompareZonesResponse");
    private final static QName _GetAQI_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAQI");
    private final static QName _GetAQIResponse_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAQIResponse");
    private final static QName _GetAirQuality_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAirQuality");
    private final static QName _GetAirQualityResponse_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAirQualityResponse");
    private final static QName _GetAllZonesQuality_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAllZonesQuality");
    private final static QName _GetAllZonesQualityResponse_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "GetAllZonesQualityResponse");
    private final static QName _AirQuality_QNAME = new QName("http://ws.air_quality_service.smartcity.com/", "airQuality");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.smartcity.air_quality_service.ws
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CompareZones }
     * 
     * @return
     *     the new instance of {@link CompareZones }
     */
    public CompareZones createCompareZones() {
        return new CompareZones();
    }

    /**
     * Create an instance of {@link CompareZonesResponse }
     * 
     * @return
     *     the new instance of {@link CompareZonesResponse }
     */
    public CompareZonesResponse createCompareZonesResponse() {
        return new CompareZonesResponse();
    }

    /**
     * Create an instance of {@link GetAQI }
     * 
     * @return
     *     the new instance of {@link GetAQI }
     */
    public GetAQI createGetAQI() {
        return new GetAQI();
    }

    /**
     * Create an instance of {@link GetAQIResponse }
     * 
     * @return
     *     the new instance of {@link GetAQIResponse }
     */
    public GetAQIResponse createGetAQIResponse() {
        return new GetAQIResponse();
    }

    /**
     * Create an instance of {@link GetAirQuality }
     * 
     * @return
     *     the new instance of {@link GetAirQuality }
     */
    public GetAirQuality createGetAirQuality() {
        return new GetAirQuality();
    }

    /**
     * Create an instance of {@link GetAirQualityResponse }
     * 
     * @return
     *     the new instance of {@link GetAirQualityResponse }
     */
    public GetAirQualityResponse createGetAirQualityResponse() {
        return new GetAirQualityResponse();
    }

    /**
     * Create an instance of {@link GetAllZonesQuality }
     * 
     * @return
     *     the new instance of {@link GetAllZonesQuality }
     */
    public GetAllZonesQuality createGetAllZonesQuality() {
        return new GetAllZonesQuality();
    }

    /**
     * Create an instance of {@link GetAllZonesQualityResponse }
     * 
     * @return
     *     the new instance of {@link GetAllZonesQualityResponse }
     */
    public GetAllZonesQualityResponse createGetAllZonesQualityResponse() {
        return new GetAllZonesQualityResponse();
    }

    /**
     * Create an instance of {@link AirQuality }
     * 
     * @return
     *     the new instance of {@link AirQuality }
     */
    public AirQuality createAirQuality() {
        return new AirQuality();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CompareZones }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CompareZones }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "CompareZones")
    public JAXBElement<CompareZones> createCompareZones(CompareZones value) {
        return new JAXBElement<>(_CompareZones_QNAME, CompareZones.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CompareZonesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CompareZonesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "CompareZonesResponse")
    public JAXBElement<CompareZonesResponse> createCompareZonesResponse(CompareZonesResponse value) {
        return new JAXBElement<>(_CompareZonesResponse_QNAME, CompareZonesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAQI }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAQI }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAQI")
    public JAXBElement<GetAQI> createGetAQI(GetAQI value) {
        return new JAXBElement<>(_GetAQI_QNAME, GetAQI.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAQIResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAQIResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAQIResponse")
    public JAXBElement<GetAQIResponse> createGetAQIResponse(GetAQIResponse value) {
        return new JAXBElement<>(_GetAQIResponse_QNAME, GetAQIResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAirQuality }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAirQuality }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAirQuality")
    public JAXBElement<GetAirQuality> createGetAirQuality(GetAirQuality value) {
        return new JAXBElement<>(_GetAirQuality_QNAME, GetAirQuality.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAirQualityResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAirQualityResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAirQualityResponse")
    public JAXBElement<GetAirQualityResponse> createGetAirQualityResponse(GetAirQualityResponse value) {
        return new JAXBElement<>(_GetAirQualityResponse_QNAME, GetAirQualityResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAllZonesQuality }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAllZonesQuality }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAllZonesQuality")
    public JAXBElement<GetAllZonesQuality> createGetAllZonesQuality(GetAllZonesQuality value) {
        return new JAXBElement<>(_GetAllZonesQuality_QNAME, GetAllZonesQuality.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAllZonesQualityResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAllZonesQualityResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "GetAllZonesQualityResponse")
    public JAXBElement<GetAllZonesQualityResponse> createGetAllZonesQualityResponse(GetAllZonesQualityResponse value) {
        return new JAXBElement<>(_GetAllZonesQualityResponse_QNAME, GetAllZonesQualityResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AirQuality }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AirQuality }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws.air_quality_service.smartcity.com/", name = "airQuality")
    public JAXBElement<AirQuality> createAirQuality(AirQuality value) {
        return new JAXBElement<>(_AirQuality_QNAME, AirQuality.class, null, value);
    }

}
