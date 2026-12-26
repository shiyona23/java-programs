import java.util.Arrays;

public class Arrayequals {
    public static void main(String[] args) {
	int[] a = {30000, 20000, 40000, 25000};
	int[] b = {20000, 40000, 50000, 60000};
	Arrays.sort(a);
	Sylstem.out.println("Sorted Array : " + Arrays.toString(a));
if(Arrays.equals(a,b)) {
System.out.println("Both arrays are equal");
}
else {
System.out.println("Both arrays are not equal");
}
}
}