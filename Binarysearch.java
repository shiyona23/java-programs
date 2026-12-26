
import java.util.Scanner;

public class Binarysearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        System.out.println("Enter number to search:");
        int key = sc.nextInt();

        int low = 0;
        int high = arr.length - 1;
        int found = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                found = mid;
                break;
            }
            else if (arr[mid] < key) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (found != -1) {
            System.out.println("Found at position " + (found + 1));
        }
        else {
            System.out.println("Not found");
        }

        sc.close();
    }
}
