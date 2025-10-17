import java.awt.*;
import java.util.Scanner;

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
