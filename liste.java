import java.util.ArrayList;
import java.util.LinkedList;
public class liste{
public static void main(String [] args)
{
ArrayList<String>arrayList=new ArrayList<>();
arrayList.add("Apple");
arrayList.add("Banana");
arrayList.add("Mango");
for(String fruit: arrayList){
System.out.println(fruit);
}
arrayList.remove("Banana");
LinkedList<String>linkedList=new LinkedList<>();
  linkedList.add("Red"); 
        linkedList.add("Green"); 
        linkedList.add("Blue"); 
        linkedList.add("Yellow"); 
        System.out.println("\nElements in LinkedList:"); 
        for (String color : linkedList) { 
            System.out.println(color);
}
  linkedList.addFirst("Black"); 
 
        // Removing last element 
        linkedList.removeLast(); 
 
        System.out.println("LinkedList after modifications: " + linkedList); 
    }
}