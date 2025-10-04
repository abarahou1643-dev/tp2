import java.util.Scanner;

public class Exercice3 {
    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille de la matrice n x n : ");
        int n = sc.nextInt();

        int[][] mat = new int[n][n];
        int num = 1;
        int top = 0, bottom = n - 1, left = 0, right = n - 1;

        while (top <= bottom && left <= right) {
            // Remplir la ligne du haut
            for (int i = left; i <= right; i++) {
                mat[top][i] = num++;
            }
            top++;

            // Remplir la colonne de droite
            for (int i = top; i <= bottom; i++) {
                mat[i][right] = num++;
            }
            right--;

            // Remplir la ligne du bas
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    mat[bottom][i] = num++;
                }
                bottom--;
            }

            // Remplir la colonne de gauche
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    mat[i][left] = num++;
                }
                left++;
            }
        }

        System.out.println("Matrice spirale :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
