package tp3;

import java.io.Serial;
import java.io.Serializable;

public class AutoMobile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String immatriculation;
    private String nom;
    private String marque;

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }


}
