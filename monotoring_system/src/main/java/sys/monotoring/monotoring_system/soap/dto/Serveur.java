package sys.monotoring.monotoring_system.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Serveur", namespace = "http://monotoring.sys/soap")
public class Serveur {

    @XmlElement(namespace = "http://monotoring.sys/soap")
    private long id;
    @XmlElement(namespace = "http://monotoring.sys/soap")
    private String name;
    @XmlElement(namespace = "http://monotoring.sys/soap")
    private String ipAddress;
    @XmlElement(namespace = "http://monotoring.sys/soap")
    private boolean status;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
