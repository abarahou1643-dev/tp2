import java.util.Scanner;

public class Exercice9 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille de la matrice carrée : ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += mat[i][i];
            diag2 += mat[i][n - 1 - i];
        }

        System.out.println("Valeur absolue de la différence : " + Math.abs(diag1 - diag2));
    }
}
