package tp1;

public class EntrePatientDisplay {
    private Afficheur display;

    public EntrePatientDisplay(Afficheur display) {
        this.display = display;
    }

    public void afficherEntreNom() {
        this.display.afficherMessage("Nom du patient :");
    }

    public void afficherEntreID() {
        this.display.afficherMessage("ID du patient :");
    }
}
