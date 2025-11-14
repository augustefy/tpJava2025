package tp3;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;

public class AutoTheque implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private ArrayList<AutoMobile> automobiles;

    public AutoTheque(ArrayList<AutoMobile> automobiles) {
        this.automobiles = automobiles;
    }

    public AutoTheque() {
        this.automobiles = new ArrayList<>();
    }

    public ArrayList<AutoMobile> getAutomobiles() {
        return automobiles;
    }

    public void setAutomobiles(ArrayList<AutoMobile> automobiles) {
        this.automobiles = automobiles;
    }

    public void ajouterAutomobile(AutoMobile auto) {
        automobiles.add(auto);
    }

    @Override
    public String toString() {
        return "AutoTheque{" + "automobiles=" + automobiles + '}';
    }
}