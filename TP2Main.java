import java.util.Scanner;

public class TP2Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n=== TP2 Menu ===");
            System.out.println("1. Sous-suite maximale croissante");
            System.out.println("2. Tableau pivot");
            System.out.println("3. Matrice spirale");
            System.out.println("4. Rectangle de 1 dans une matrice binaire");
            System.out.println("5. Permutation circulaire");
            System.out.println("6. Sous-tableau de somme maximale (Kadane)");
            System.out.println("7. Fréquence majoritaire");
            System.out.println("8. Nombres absents");
            System.out.println("9. Somme diagonales");
            System.out.println("10. Matrice magique 3x3");
            System.out.println("0. Quitter");
            System.out.print("Choisissez un exercice (0-10) : ");

            choix = sc.nextInt();

            switch (choix) {
                case 1 -> Exercice1.run();
                case 2 -> Exercice2.run();
                case 3 -> Exercice3.run();
                case 4 -> Exercice4.run();
                case 5 -> Exercice5.run();
                case 6 -> Exercice6.run();
                case 7 -> Exercice7.run();
                case 8 -> Exercice8.run();
                case 9 -> Exercice9.run();
                case 10 -> Exercice10.run();
                case 0 -> System.out.println("Fin du programme.");
                default -> System.out.println("Option invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}
