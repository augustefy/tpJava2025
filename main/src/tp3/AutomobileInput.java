package tp3;

public class AutomobileInput {

    private final Saisisseur saisisseur;
    private final Afficheur afficheur;

    public AutomobileInput(Saisisseur saisisseur, Afficheur afficheur) {
        this.saisisseur = saisisseur;
        this.afficheur = afficheur;
    }

    public AutoMobile saisirAutomobile() {
        afficheur.afficherMessage("Immatriculation: ");
        String immat = saisisseur.collecterString();
        afficheur.afficherMessage("Nom: ");
        String nom = saisisseur.collecterString();
        afficheur.afficherMessage("Marque: ");
        String marque = saisisseur.collecterString();

        AutoMobile a = new AutoMobile();
        a.setImmatriculation(immat);
        a.setNom(nom);
        a.setMarque(marque);
        return a;
    }
}