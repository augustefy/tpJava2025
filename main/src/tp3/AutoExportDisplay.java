package tp3;

public class AutoExportDisplay {

    private final Afficheur afficheur;

    public AutoExportDisplay(Afficheur afficheur) {
        this.afficheur = afficheur;
    }

    public void afficherDebutExport() {
        afficheur.afficherMessage("=== Exportation des automobiles ===");
    }

    public void afficherSucces() {
        afficheur.afficherMessage("Export réussi.\n");
    }

    public void afficherErreur() {
        afficheur.afficherMessage("Erreur lors de l'export.\n");
    }
}