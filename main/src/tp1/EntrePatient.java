package tp1;

public class EntrePatient {

    private Saisisseur enter;

    public EntrePatient(Saisisseur enter) {
        this.enter = enter;
    }

    public String entreNomPatient() {
        String nom = enter.collecterString();
        return nom;
    }

    public int entreIdPatient() {
        int id = enter.collecterInt();
        return id;
    }
}
