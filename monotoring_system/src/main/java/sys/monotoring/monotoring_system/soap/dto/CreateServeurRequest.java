package sys.monotoring.monotoring_system.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CreateServeurRequest", namespace = "http://monotoring.sys/soap")
@XmlAccessorType(XmlAccessType.FIELD)
public class CreateServeurRequest {
    @XmlElement(required = true) private String name;
    @XmlElement(required = true) private String ipAddress;
    // getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}