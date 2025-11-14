package tp1;

import java.util.ArrayList;

public class ListPatientDisplay {

    private Afficheur display;

    private PatientTheque patients;


    public ListPatientDisplay(Afficheur display, PatientTheque patients) {
        this.display = display;
        this.patients = patients;
    }

    public void start() {
        ArrayList<Patient> liste = patients.getPatients();

        display.afficherMessage("Liste des patients :");

        for (Patient p : liste) {
            display.afficherMessage("- " + p.toString());
        }

        if (liste.isEmpty()) {
            display.afficherMessage("Aucun patient remplie");
        }
    }
}
