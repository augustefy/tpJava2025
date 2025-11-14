package tp3;

public class AutoImportInput {

    private final Saisisseur saisisseur;
    private final Afficheur afficheur;

    public AutoImportInput(Saisisseur saisisseur, Afficheur afficheur) {
        this.saisisseur = saisisseur;
        this.afficheur = afficheur;
    }

    public String saisirCheminFichier() {
        afficheur.afficherMessage("Nom du fichier à lire: ");
        return saisisseur.collecterString();
    }
}