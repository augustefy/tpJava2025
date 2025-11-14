package basics;

import java.util.Scanner;

public class Saisisseur {
    private Scanner clavier;

    public Saisisseur(){
        this.clavier = new Scanner(System.in);
    }
    public Scanner getClavier() {
        return clavier;
    }

    public void setClavier(Scanner clavier) {
        this.clavier = clavier;
    }

    public int collecterInt() {
        return clavier.nextInt();
    }

    public String collecterString() {
        return clavier.nextLine();
    }
}
