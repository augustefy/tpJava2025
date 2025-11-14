package tp1;

public class Patient {
    private String nom;

    public Patient(String nom, int numero) {
        this.nom = nom;
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    private int numero;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "tp1.Patient{" + "nom='" + nom + "', num ='" +  numero + "'}";
    }
}
