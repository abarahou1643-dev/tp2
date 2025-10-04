import java.util.Scanner;

public class Exercice10 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        int n = 3;
        int[][] mat = new int[n][n];
        System.out.println("Entrez les éléments de la matrice 3x3 :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        if (isMagicSquare(mat)) {
            System.out.println("La matrice est magique !");
        } else {
            System.out.println("La matrice n'est pas magique !");
        }
    }

    private static boolean isMagicSquare(int[][] mat) {
        int n = 3;
        int sum = 0;
        for (int j = 0; j < n; j++) sum += mat[0][j]; // somme de la première ligne

        // vérifier lignes
        for (int i = 1; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) rowSum += mat[i][j];
            if (rowSum != sum) return false;
        }

        // vérifier colonnes
        for (int j = 0; j < n; j++) {
            int colSum = 0;
            for (int i = 0; i < n; i++) colSum += mat[i][j];
            if (colSum != sum) return false;
        }

        // vérifier diagonales
        int diag1 = mat[0][0] + mat[1][1] + mat[2][2];
        int diag2 = mat[0][2] + mat[1][1] + mat[2][0];
        return diag1 == sum && diag2 == sum;
    }
}
