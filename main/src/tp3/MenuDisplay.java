package tp3;

public class MenuDisplay {
    private final Afficheur display;

    public MenuDisplay(Afficheur display) {
        this.display = display;
    }

    public void display() {
        display.afficherMessage("=========== MENU LOCATION ===========\n");
        display.afficherMessage("1. Ajouter une automobile\n");
        display.afficherMessage("2. Lister les automobiles\n");
        display.afficherMessage("3. Louer une automobile\n");
        display.afficherMessage("4. Retourner une automobile\n");
        display.afficherMessage("5. Quitter\n");
        display.afficherMessage("Choix : ");
    }
}