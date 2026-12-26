interface Father {
void fatherProperty();
}
interface Mother {
void motherProperty();
}
interface Grandfather {
void grandfatherProperty();
}
class Child implements Father, Mother, Grandfather {
public void fatherProperty() {
System.out.println("Cars");
}
public void motherProperty() {
System.out.println("Sarees");
}
public void grandfatherProperty() {
System.out.println("Fruits");
}
}
public class Multipleinheritance{
public static void main(String[] args) {
Child c = new Child();
c.fatherProperty();
c.motherProperty();
c.grandfatherProperty();
}
}
