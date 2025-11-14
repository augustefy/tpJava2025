package tp3;

public class AutomobileDisplay {

    private final Afficheur afficheur;

    public AutomobileDisplay(Afficheur afficheur) {
        this.afficheur = afficheur;
    }

    public void afficherDebutCreation() {
        afficheur.afficherMessage("=== Nouvelle automobile ===");
    }

    public void afficherConfirmation(AutoMobile auto) {
        afficheur.afficherMessage("Automobile ajoutée : "
                + auto.getImmatriculation() + " - "
                + auto.getNom() + " (" + auto.getMarque() + ")");
    }

    public void afficherListe(AutoTheque autoTheque) {
        afficheur.afficherMessage("=== Liste des automobiles ===");
        for (AutoMobile a : autoTheque.getAutomobiles()) {
            if (a instanceof Camion c) {
                afficheur.afficherMessage(a.getImmatriculation() + " - " + a.getNom() + " (" + a.getMarque() + "), benne=" + c.getBenneSize());
            } else {
                afficheur.afficherMessage(a.getImmatriculation() + " - " + a.getNom() + " (" + a.getMarque() + ")");
            }
        }
    }
}