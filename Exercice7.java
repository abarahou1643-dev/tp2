import java.util.Scanner;
import java.util.HashMap;

public class Exercice7 {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int majority = findMajority(arr);
        if (majority != -1) {
            System.out.println("L'élément majoritaire est : " + majority);
        } else {
            System.out.println("Il n'y a pas d'élément majoritaire.");
        }
    }

    private static int findMajority(int[] arr) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        int n = arr.length;
        for (int num : arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
            if (countMap.get(num) > n / 2) {
                return num;
            }
        }
        return -1;
    }
}
