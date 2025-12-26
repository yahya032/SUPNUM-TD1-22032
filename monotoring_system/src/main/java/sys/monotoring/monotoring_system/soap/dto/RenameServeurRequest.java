package sys.monotoring.monotoring_system.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "RenameServeurRequest", namespace = "http://monotoring.sys/soap")
@XmlAccessorType(XmlAccessType.FIELD)
public class RenameServeurRequest {
    @XmlElement private long id;
    @XmlElement private String newName;
    // getters setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNewName() { return newName; }
    public void setNewName(String newName) { this.newName = newName; }
}