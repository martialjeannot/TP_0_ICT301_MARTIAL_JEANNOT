interface Operation {
    double calculer(double a, double b);
}

class Addition implements Operation {
    @Override
    public double calculer(double a, double b) {
        return a + b;
    }
}

class Soustraction implements Operation {
    @Override
    public double calculer(double a, double b) {
        return a - b;
    }
}

class Multiplication implements Operation {
    @Override
    public double calculer(double a, double b) {
        return a * b;
    }
}

public class MainOCP {
    public static void main(String[] args) {

        Operation op1 = new Addition();
        Operation op2 = new Multiplication();

        System.out.println("Addition : " + op1.calculer(10, 5));
        System.out.println("Multiplication : " + op2.calculer(10, 5));
    }
}

