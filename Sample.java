import java.util.Arrays;
import java.util.Scanner;
public class Sample{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr1 = new int[n];
int[] arr2 = new int[n];
for(int i=0;i<n;i++) {
arr1[i] = sc.nextInt();
}
for(int i=0;i<n;i++){
arr2[i] = sc.nextInt();
}
Arrays.sort(arr1);
Arrays.sort(arr2);
if(Arrays.equals(arr1,arr2)){
System.out.println("Arrays are equal");
}
else
{
System.out.println("Arrays are not equal");
}
sc.close();
}
}