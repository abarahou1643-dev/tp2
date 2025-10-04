import java.util.Scanner;
import java.util.HashSet;

public class Exercice8 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Entrez les éléments du tableau (entre 1 et " + n + ") :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> present = new HashSet<>();
        for (int num : arr) {
            present.add(num);
        }

        System.out.print("Éléments manquants : ");
        for (int i = 1; i <= n; i++) {
            if (!present.contains(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
