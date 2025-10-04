import java.util.Scanner;

public class Exercice1 {
    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];
        System.out.println("Entrez les éléments :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int maxLen = 1;
        int currentLen = 1;

        for (int i = 1; i < n; i++) {
            if (t[i] > t[i - 1]) {
                currentLen++;
            } else {
                currentLen = 1;
            }
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }

        System.out.println("Longueur de la sous-suite croissante maximale : " + maxLen);
    }
}
