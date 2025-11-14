package tp3;

public class AutoImportDisplay {

    private final Afficheur afficheur;

    public AutoImportDisplay(Afficheur afficheur) {
        this.afficheur = afficheur;
    }

    public void afficherDebutImport() {
        afficheur.afficherMessage("=== Importation des automobiles ===");
    }

    public void afficherSucces() {
        afficheur.afficherMessage("Import réussi.\n");
    }

    public void afficherErreur() {
        afficheur.afficherMessage("Erreur lors de l'import.\n");
    }
}