import java.util.Scanner;
import java.util.HashSet;

public class Exercice5 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (isCircularPermutation(arr, n)) {
            System.out.println("Le tableau est une permutation circulaire valide.");
        } else {
            System.out.println("Le tableau n'est pas une permutation circulaire valide.");
        }
    }

    private static boolean isCircularPermutation(int[] arr, int n) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (num < 1 || num > n || set.contains(num)) {
                return false;
            }
            set.add(num);
        }
        return true; // Contient tous les entiers de 1 à n sans répétition
    }
}
