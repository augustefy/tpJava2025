package tp1;

public class GestionEntrePatient {
    private Saisisseur saisisseur;
    private Afficheur afficheur;

    public GestionEntrePatient(Saisisseur saisisseur, Afficheur afficheur) {
        this.saisisseur = saisisseur;
        this.afficheur = afficheur;
    }


    private void start() {
        EntrePatientDisplay display = new EntrePatientDisplay(this.afficheur);
        EntrePatient enter =  new EntrePatient(this.saisisseur);
        if (enter != null &&  display != null) {
            display.afficherEntreNom();
            String nom = enter.entreNomPatient();
            display.afficherEntreID();
            int id = enter.entreIdPatient();
        }
        else {
            this.afficheur.afficherMessage("PB manque des class");
        }
    }
}
