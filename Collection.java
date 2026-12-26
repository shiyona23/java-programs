import java.util.*;
import java.util.ArrayList;
public class Collection{
public static void main(String[] args){
ArrayList<String> list = new ArrayList<>();
list.add("Apple");
list.add("Orange");
list.add("Grapes");
list.add("Mango");
System.out.println("List: " +list);
System.out.println("Add: "+list.add("kiwi"));
System.out.println("Get: "+list.get(1));
list.set(1,"grapes");
System.out.println("After set:" +list);
System.out.println("Remove:" +list.remove("Mango"));

System.out.println("size:"+list.size());
System.out.println("Contains apple:"+list.contains("Apple"));
System.out.println("Index of Orange:"+ list.indexOf("Orange"));
System.out.println("Is Empty:"+list.isEmpty());
}
}



