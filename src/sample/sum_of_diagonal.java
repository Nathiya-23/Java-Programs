package two_dimensional_array;

import java.util.*;

public class sum_of_diagonal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[][] = new int[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        for(int i = 0; i < n; i++) {
            sum = sum + arr[i][i];
        }

        System.out.println("Primary Diagonal Sum: " + sum);
    }
}
