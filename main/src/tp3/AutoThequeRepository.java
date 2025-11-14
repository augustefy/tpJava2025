package tp3;

import java.io.IOException;

public interface AutoThequeRepository {
    void exporter(AutoTheque autoTheque, String filePath) throws IOException;
    AutoTheque importer(String filePath) throws IOException, ClassNotFoundException;
}