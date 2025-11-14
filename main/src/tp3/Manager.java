package tp3;

public class Manager {

    public Manager() {
    }

    public void startAppCars() {
        AutoThequeRepository repository = new FileAutoThequeRepository();
        Afficheur afficheur = new Afficheur();
        Saisisseur clavier = new Saisisseur();
        AppManager appManager = new AppManager(afficheur, clavier, repository);
        appManager.run();
    }
}