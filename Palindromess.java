import java.util.Scanner;
public class Palindromess{
public static void main(String [] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int temp = n;
int reverse = 0;
int digit = 1;
while(n>0){
int digit = temp;
reverse = reverse * 10 + digit;
n = n/10;
if(temp == reverse)
{
System.out.println(n + "This is a palindrome");
}
else
{
System.out.println(n+ "This is not ");
}
}


