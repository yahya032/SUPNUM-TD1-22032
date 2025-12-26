package sys.monotoring.monotoring_system.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "StopServeurResponse", namespace = "http://monotoring.sys/soap")
@XmlAccessorType(XmlAccessType.FIELD)
public class StopServeurResponse {

    @XmlElement private boolean success;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}