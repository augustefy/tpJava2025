package tp3;

import java.util.ArrayList;

public class StubAutomobile {

    private ArrayList<AutoMobile> automobiles;

    public StubAutomobile() {
        AutoMobile a1 = new AutoMobile();
        a1.setImmatriculation("AA-111-AA");
        a1.setNom("Clio");
        a1.setMarque("Renault");

        AutoMobile a2 = new AutoMobile();
        a2.setImmatriculation("BB-222-BB");
        a2.setNom("208");
        a2.setMarque("Peugeot");

        Camion c1 = new Camion();
        c1.setImmatriculation("CC-333-CC");
        c1.setNom("Actros");
        c1.setMarque("Mercedes");
        c1.setBenneSize(12);

        Camion c2 = new Camion();
        c2.setImmatriculation("DD-444-DD");
        c2.setNom("TGS");
        c2.setMarque("MAN");
        c2.setBenneSize(15);

        automobiles = new ArrayList<>();
        automobiles.add(a1);
        automobiles.add(a2);
        automobiles.add(c1);
        automobiles.add(c2);
    }

    public StubAutomobile(ArrayList<AutoMobile> automobiles) {
        this.automobiles = new ArrayList<>(automobiles);
    }

    public ArrayList<AutoMobile> getAutomobiles() {
        return automobiles;
    }

    public void setAutomobiles(ArrayList<AutoMobile> automobiles) {
        this.automobiles = automobiles;
    }
}