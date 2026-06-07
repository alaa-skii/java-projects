package exo2siri2;

public class Main {
    public static void main(String[] args) {
        Camion c1 = new Camion(400, 310.20, "456789b1", 2004, "Toyota");
        c1.charger(5);
        System.out.println("La charge du camion est " + c1.poidsChargement);
    }
}
