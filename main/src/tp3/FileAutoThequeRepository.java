package tp3;

import java.io.*;
import java.util.ArrayList;

public class FileAutoThequeRepository implements AutoThequeRepository {

    public FileAutoThequeRepository() {
    }

    @Override
    public void exporter(AutoTheque autoTheque, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(autoTheque.getAutomobiles());
        }
    }

    @Override
    public AutoTheque importer(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            ArrayList<AutoMobile> automobiles = (ArrayList<AutoMobile>) ois.readObject();
            return new AutoTheque(automobiles);
        }
    }
}