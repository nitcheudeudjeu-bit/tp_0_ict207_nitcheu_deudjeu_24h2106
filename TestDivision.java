// Classe Division (pas public car tout est dans le même fichier)
class Division {
    private double numerateur;
    private double denominateur;

    // Constructeur
    public Division(double numerateur, double denominateur) {
        this.numerateur = numerateur;
        this.denominateur = denominateur;
    }

    // Méthode d'instance
    public double diviser() {
        if (denominateur == 0) {
            throw new ArithmeticException("Erreur : division par zéro");
        }
        return numerateur / denominateur;
    }

    // Méthode de classe (statique)
    public static double diviser(double numerateur, double denominateur) {
        if (denominateur == 0) {
            throw new ArithmeticException("Erreur : division par zéro");
        }
        return numerateur / denominateur;
    }
}

// Classe principale pour tester
public class TestDivision {
    public static void main(String[] args) {
        System.out.println("Test méthode d'instance :");
        Division d1 = new Division(10, 2);
        System.out.println(d1.diviser());

        System.out.println("\nTest méthode de classe :");
        System.out.println(Division.diviser(10, 2));
    }
}

