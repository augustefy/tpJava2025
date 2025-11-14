package tp1;

import java.util.*;

public class PatientTheque {
    ArrayList<Patient> Patients;

    public PatientTheque(ArrayList<Patient> patients) {
        Patients = patients;
    }

    public PatientTheque() {
    }


    public void setPatients(ArrayList<Patient> patients) {
        Patients = patients;
    }

    public ArrayList<Patient> getPatients() {
        return Patients;
    }

    public void ajouterPatient (Patient patient){
        Patients.add(patient);
    }

    @Override
    public String toString() {
        return "tp1.PatientTheque{" +"Patients=" + Patients + '}';
    }
}
