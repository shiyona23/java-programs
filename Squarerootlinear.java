
import java.util.Scanner;
public class Squarerootlinear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sqrt = -1;
        for (int i = 1; i <= n; i++) {
            if (i * i == n) {
                sqrt = i;
                break;
            }
        }
if (sqrt != -1) {
System.out.println("Square root = " + sqrt);
 }
 else {
            System.out.println("Perfect square root not found");
        }

        sc.close();
    }
}
