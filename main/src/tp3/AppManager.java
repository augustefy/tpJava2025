package tp3;

import java.io.IOException;

public class AppManager {

    private final AutoTheque autoTheque;
    private final MenuDisplay menu;
    private final Saisisseur saisisseur;
    private final Afficheur afficheur;
    private final AutoThequeRepository repository;
    private final AutomobileDisplay autoDisplay;
    private final AutomobileInput autoSaisie;
    private final AutoImportDisplay importDisplay;
    private final AutoImportInput importSaisie;
    private final AutoExportDisplay exportDisplay;
    private final AutoExportInput exportSaisie;

    public AppManager(Afficheur afficheur, Saisisseur saisisseur, FileAutoThequeRepository repository) {
        this.afficheur = afficheur;
        this.saisisseur = saisisseur;
        this.repository = repository;
        this.menu = new MenuDisplay(afficheur);
        this.autoTheque = new AutoTheque(new StubAutomobile().getAutomobiles());
        this.autoDisplay = new AutomobileDisplay(afficheur);
        this.autoSaisie = new AutomobileInput(saisisseur, afficheur);
        this.importDisplay = new AutoImportDisplay(afficheur);
        this.importSaisie = new AutoImportInput(saisisseur, afficheur);
        this.exportDisplay = new AutoExportDisplay(afficheur);
        this.exportSaisie = new AutoExportInput(saisisseur, afficheur);
    }

    public void run() {
        boolean running = true;
        while (running) {
            menu.display();
            int choix = saisisseur.collecterInt();
            switch (choix) {
                case 1 -> ajouterAutomobile();
                case 2 -> listerAutomobiles();
                case 3 -> exporter();
                case 4 -> importer();
                case 5 -> running = false;
                default -> afficheur.afficherMessage("Choix invalide\n");
            }
        }
    }
    private void ajouterAutomobile() {
        autoDisplay.afficherDebutCreation();
        AutoMobile a = autoSaisie.saisirAutomobile();
        autoTheque.ajouterAutomobile(a);
        autoDisplay.afficherConfirmation(a);
    }

    private void listerAutomobiles() {
        for (AutoMobile a : autoTheque.getAutomobiles()) {
            if (a instanceof Camion c) {
                afficheur.afficherMessage(a.getImmatriculation() + " - " + a.getNom() + " (" + a.getMarque() + "), benne=" + c.getBenneSize() + "\n");
            } else {
                afficheur.afficherMessage(a.getImmatriculation() + " - " + a.getNom() + " (" + a.getMarque() + ")\n");
            }
        }
    }

    private void exporter() {
        exportDisplay.afficherDebutExport();
        String path = exportSaisie.saisirCheminFichier();
        try {
            repository.exporter(autoTheque, path);
            exportDisplay.afficherSucces();
        } catch (Exception e) {
            exportDisplay.afficherErreur();
        }
    }

    private void importer() {
        importDisplay.afficherDebutImport();
        String path = importSaisie.saisirCheminFichier();
        try {
            AutoTheque loaded = repository.importer(path);
            autoTheque.setAutomobiles(loaded.getAutomobiles());
            importDisplay.afficherSucces();
        } catch (Exception e) {
            importDisplay.afficherErreur();
        }
    }
}