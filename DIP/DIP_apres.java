interface FileLoader {
    String load(String file);
}

interface DataStorage {
    void save(String data);
}

class CsvFileLoader implements FileLoader {
    public String load(String file) {
        return "Données du fichier CSV";
    }
}

class DataGateway implements DataStorage {
    public void save(String data) {
        System.out.println("Sauvegarde BD : " + data);
    }
}

public class DataImporter {
    private FileLoader loader;
    private DataStorage storage;

    public DataImporter(FileLoader loader, DataStorage storage) {
        this.loader = loader;
        this.storage = storage;
    }

    public void importData(String file) {
        String data = loader.load(file);
        storage.save(data);
    }
}
