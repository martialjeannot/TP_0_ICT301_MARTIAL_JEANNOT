class CsvFileLoader {
    public String load(String file) {
        return "Données du fichier CSV";
    }
}

class DataGateway {
    public void save(String data) {
        System.out.println("Sauvegarde BD : " + data);
    }
}

public class DataImporter {
    private CsvFileLoader loader = new CsvFileLoader();
    private DataGateway gateway = new DataGateway();

    public void importData(String file) {
        String data = loader.load(file);
        gateway.save(data);
    }
}
