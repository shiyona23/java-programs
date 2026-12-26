import java.util.Scanner;
public class Linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Enter the number to search:");
        int key = sc.nextInt();
        int position = -1;
        for (int i = 0; i < arr.length; i++) {
        if (arr[i] == key) {
        position = i;
         break;
            }
        }
        if (position != -1) {
            System.out.println("Found at position " + (position + 1));
        }
        else {
            System.out.println("Not found");
        }

        sc.close();
    }
}
