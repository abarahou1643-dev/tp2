import java.util.Scanner;

public class Exercice4 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le nombre de lignes : ");
        int rows = sc.nextInt();
        System.out.print("Entrez le nombre de colonnes : ");
        int cols = sc.nextInt();

        int[][] mat = new int[rows][cols];
        System.out.println("Entrez les éléments de la matrice (0 ou 1) :");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int maxArea = 0;
        int maxRow = 0, maxCol = 0, maxHeight = 0, maxWidth = 0;

        // Parcours de chaque cellule comme coin supérieur gauche
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 1) {
                    int width = Integer.MAX_VALUE;
                    for (int k = i; k < rows && mat[k][j] == 1; k++) {
                        int w = 0;
                        while (w + j < cols && mat[k][j + w] == 1) {
                            w++;
                        }
                        width = Math.min(width, w);
                        int height = k - i + 1;
                        int area = width * height;
                        if (area > maxArea) {
                            maxArea = area;
                            maxRow = i;
                            maxCol = j;
                            maxHeight = height;
                            maxWidth = width;
                        }
                    }
                }
            }
        }

        System.out.println("Plus grand rectangle de 1 :");
        System.out.println("Coin supérieur gauche : (" + maxRow + ", " + maxCol + ")");
        System.out.println("Largeur : " + maxWidth + ", Hauteur : " + maxHeight);
        System.out.println("Surface : " + maxArea);
    }
}
