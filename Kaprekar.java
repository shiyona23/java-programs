import java.util.Scanner;
public class Kaprekar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int square = n * n;
        int temp = n;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        int divisor = (int)Math.pow(10, digits);
        int right = square % divisor;
        int left = square / divisor;

        if (left + right == n) {
            System.out.println(n + " is a Kaprekar number");
        } else {
            System.out.println(n + " is not a Kaprekar number");
        }
        sc.close();
    }
}
