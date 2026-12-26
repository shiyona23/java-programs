import java.util.Scanner;
public class StringLength{
public static void main(String[] args) {
String s = "Java Programming";
System.out.println("Length: " +s.length());
System.out.println("Character:" + s.charAt(2));
System.out.println("Substring:" +s.substring(5));
System.out.println("uppercase:" +s.toUpperCase());
System.out.println("lowercase:" + s.toLowerCase());
System.out.println("Contains:" + s.contains("java"));
System.out.println("Index: " +s.indexOf("p"));
System.out.println("Replace:" + "java".replace('a','o'));
}
}