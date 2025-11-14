package tp1;

import java.util.ArrayList;

public class StubPatient {
    private PatientTheque patients;


    public StubPatient(PatientTheque patients) {
        Patient a = new Patient("Toto", 1);
        Patient b = new Patient("Tata", 2);
        Patient c = new Patient("Titi", 3);
        Patient d = new Patient("Tutu", 4);
        Patient e = new Patient("Tété", 5);
        ArrayList<Patient> listePatients = new ArrayList<>();
        listePatients.add(a);
        listePatients.add(b);
        listePatients.add(c);
        listePatients.add(d);
        listePatients.add(e);

        this.patients = new PatientTheque(listePatients);
    }
}
