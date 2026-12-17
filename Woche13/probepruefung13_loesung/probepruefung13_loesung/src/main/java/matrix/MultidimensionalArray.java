package matrix;

import java.util.Arrays;

public class MultidimensionalArray {

    public static int[][] max_compare(int[] A, int[] B) {
        int[][] C = new int[A.length][B.length];

        // Erste Spalte aus A und erste Zeile aus B übernehmen (ab Index 1)
        for (int i = 1; i < A.length; i++) {
            C[i][0] = A[i];
        }
        for (int j = 1; j < B.length; j++) {
            C[0][j] = B[j];
        }
        C[0][0] = 0; // laut Aufgabenstellung

        // Restliche Felder: Maximum aus oberem und linkem Nachbarn
        for (int i = 1; i < A.length; i++) {
            for (int j = 1; j < B.length; j++) {
                C[i][j] = Math.max(C[i - 1][j], C[i][j - 1]);
            }
        }
        return C;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(max_compare(new int[]{1, 2, 18}, new int[]{3, 7, 2})));
        // sollte [[0, 7, 2], [2, 7, 7], [18, 18, 18]] ergeben
    }
}
