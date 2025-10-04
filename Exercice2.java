import java.util.Scanner;

public class Exercice2 {
    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];
        System.out.println("Entrez les éléments :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int[] prefixMax = new int[n];
        int[] suffixMin = new int[n];

        prefixMax[0] = t[0];
        for (int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(prefixMax[i - 1], t[i]);
        }

        suffixMin[n - 1] = t[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(suffixMin[i + 1], t[i]);
        }

        System.out.println("Pivots :");
        for (int i = 0; i < n; i++) {
            int leftMax = (i == 0) ? Integer.MIN_VALUE : prefixMax[i - 1];
            int rightMin = (i == n - 1) ? Integer.MAX_VALUE : suffixMin[i + 1];
            if (t[i] >= leftMax && t[i] <= rightMin) {
                System.out.print(t[i] + " ");
            }
        }
        System.out.println();
    }
}
