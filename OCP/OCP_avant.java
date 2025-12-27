class Calculateur {

    public double calculer(String operation, double a, double b) {

        if (operation.equals("addition")) {
            return a + b;
        } else if (operation.equals("soustraction")) {
            return a - b;
        } else if (operation.equals("multiplication")) {
            return a * b;
        }

        return 0;
    }
}

public class MainOCP {
    public static void main(String[] args) {
        Calculateur calculateur = new Calculateur();

        System.out.println("Addition : " + calculateur.calculer("addition", 10, 5));
        System.out.println("Multiplication : " + calculateur.calculer("multiplication", 10, 5));
    }
}
