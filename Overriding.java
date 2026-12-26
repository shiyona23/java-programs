class Animal {
void sound() {
System.out.println("Animal make a sound");
}
}
class Dog extends Animal{

void sound() {
//super.sound() : it will be print the superclass(parent class)
System.out.println("Dog barks");
}
}
class Overriding {
public static void main(String[] args){
Dog d = new Dog();
d.sound();
}
}
