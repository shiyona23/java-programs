//input 6
// 2 7 11 15 3 6
//key 9
//op: 2 7
///  3 6 

import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int key = sc.nextInt();
        for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {
        if (arr[i] + arr[j] == key) {
        System.out.println(arr[i] + " " + arr[j]);
                }
            }
        }

        sc.close();
    }
}
