package basics;

import tp1.MenuDisplay;
import tp1.PatientTheque;
import tp1.StubPatient;

public class Manager {
    public Manager() {
    }

    public void startAppPatient() {
        PatientTheque patientTheque = new PatientTheque();
        StubPatient stubPatient = new StubPatient(patientTheque);
        Saisisseur clavier = new Saisisseur();
        Afficheur afficheur = new Afficheur();
        MenuDisplay display= new MenuDisplay(afficheur);
        display.display();

    }

}
