package tp3;

public class AutoExportInput {

    private final Saisisseur saisisseur;
    private final Afficheur afficheur;

    public AutoExportInput(Saisisseur saisisseur, Afficheur afficheur) {
        this.saisisseur = saisisseur;
        this.afficheur = afficheur;
    }

    public String saisirCheminFichier() {
        afficheur.afficherMessage("Nom du fichier à créer: ");
        return saisisseur.collecterString();
    }
}