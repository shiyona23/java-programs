
import java.util.Arrays;

public class Arraysort {
    public static void main(String[] args) {
        int[] a = {20, 15, 30, 10, 25};
        int[] b = {30, 40, 60, 44, 60};
        int[] copy = Arrays.copyOf(a, 5);
        Arrays.fill(b, 0);
        System.out.println("Original Stock: " + 	Arrays.toString(a));
        System.out.println("Backup Stock: " + 	Arrays.toString(copy));
        System.out.println("Updated Stock: " + Arrays.toString(b));
        if (Arrays.equals(a, b)) {
            System.out.println("Both arrays are equal");
        } else {
            System.out.println("Both arrays are not equal");
 }
}
}