//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v3.0.0 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
// Généré le : 2025.12.25 à 08:36:38 PM GMT 
//


package sys.monotoring.monotoring_system.soap.generated;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour anonymous complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="serveur" type="{http://monotoring.sys/soap}Serveur"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "serveur"
})
@XmlRootElement(name = "CreateServeurResponse")
public class CreateServeurResponse {

    @XmlElement(required = true)
    protected Serveur serveur;

    /**
     * Obtient la valeur de la propriété serveur.
     * 
     * @return
     *     possible object is
     *     {@link Serveur }
     *     
     */
    public Serveur getServeur() {
        return serveur;
    }

    /**
     * Définit la valeur de la propriété serveur.
     * 
     * @param value
     *     allowed object is
     *     {@link Serveur }
     *     
     */
    public void setServeur(Serveur value) {
        this.serveur = value;
    }

}
