//input = 7
// 10, 15, 20, 25, 30, 35, 40
//op: even count = 4;
//odd count = 3 
//counts are not equal

//input : 8
// 1 2 3 2 4 5 6 1
//op: longest length = 4


import java.util.Scanner;
public class EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int even = 0;
        int odd = 0;
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("Even count= " + even);
        System.out.println("Odd count = " + odd);
        if (even == odd) {
            System.out.println("Counts are equal");
        } else {
            System.out.println("Counts are not equal");
        }

        sc.close();
    }
}
