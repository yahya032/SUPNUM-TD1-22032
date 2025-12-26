package sys.monotoring.monotoring_system.soap.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import sys.monotoring.monotoring_system.soap.dto.Serveur;

@XmlRootElement(name = "GetAllServeursResponse", namespace = "http://monotoring.sys/soap")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetAllServeursResponse {
    @XmlElement(name = "serveur")
    private List<Serveur> serveur = new ArrayList<>();

    public List<Serveur> getServeur() { return serveur; }
    public void setServeur(List<Serveur> serveur) { this.serveur = serveur; }
}