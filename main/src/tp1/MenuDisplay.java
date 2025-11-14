package tp1;


public class MenuDisplay {
    private Afficheur display;


    public MenuDisplay(Afficheur display) {
        this.display = display;
    }

    public void display() {
        display.afficherMessage("=========== Menu DISPLAY ===========\n");
        display.afficherMessage("1. Entrer un nouveau patient\n");
        display.afficherMessage("2. Lister les patients \n");
        display.afficherMessage("Choix : ");
    }


}
