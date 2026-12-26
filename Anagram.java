import java.util.Scanner;
import java.util.Arrays;
public class Anagram{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter first String:");
String s1 = sc.nextLine();
System.out.println("Enter Second String:");
String s2 = sc.nextLine();
char[] a = s1.toLowerCase().toCharArray();
char[] b = s2.toLowerCase().toCharArray();
Arrays.sort(a);
Arrays.sort(b);

if(Arrays.equals(a,b)){
System.out.println("It is Anagram;");
}
else
{
System.out.println("It is  not a Anagram");
}
}
}










