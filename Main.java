public class Main{
int rollNo;
String name;
String dept;
void display() {
System.out.println("Roll number:"+ rollNo);
System.out.println("Name:"+ name);
System.out.println("Department:" + dept);
}
public static void main(String[] args){
Main s1 = new Main();
s1.rollNo = 101;
s1.name = "Shiyona";
s1.dept = "Cse";

Main s2 = new Main();
s2.rollNo = 102;
s2.name = "Srevya";
s2.dept = "Cse";

s1.display();
s2.display();
}
}