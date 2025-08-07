import java.util.Scanner;

public class Racine {
    public static void main(String[] arg) {
        // calcul de la racine carrée
        final int NFOIS = 5;
        int i;
        double x;
        double racx;

        System.out.println("Bonjour");
        System.out.println("Je vais vous calculer " + NFOIS + " racines carrées");

        for (i = 0; i < NFOIS; i++) {
            System.out.println("Donner un nombre :");
            x = Clavier.lireDouble();

            if (x < 0.0) {
                System.out.println("La racine n'existe pas.");
            } else {
                racx = Math.sqrt(x);
                System.out.println(x + " a pour racine carrée : " + racx);
            }
        }
        System.out.println("Travail terminé. Au revoir !");
    }
}

// Classe Clavier pour lire des entrées clavier
class Clavier {
    private static Scanner scanner = new Scanner(System.in);

    public static double lireDouble() {
        return scanner.nextDouble();
    }
}
