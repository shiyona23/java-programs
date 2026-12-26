import java.util.Scanner;
class Quantity{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int balance = sc.nextInt();
int rejected = 0;
int success = 0;
int product =1;
while (true) {
int price = sc.nextInt();
 if (price == 0) {
  break;
}
int quantity = sc.nextInt();
int total = price * quantity;
if (total <= balance) {
 balance = balance - total;
 System.out.println("Product " + product + " : Success");
 System.out.println("Total : " + total);
 success++;
 }
else {
System.out.println("Product " + product + " : Rejected");
rejected++;
}
product++;
}
System.out.println("Successful Purchases : " + success);
System.out.println("Rejected purchases :" + rejected);
}
}