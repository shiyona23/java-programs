import java.util.Scanner;
public class Palindromes {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            int temp = i;
            int reverse = 0;
            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp = temp / 10;
            }
            if (i == reverse) {
                System.out.println(i);
            }
        }
    }
}
