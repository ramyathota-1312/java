import java.util.*;
class ListDemo
{
public static void main(String args[])
{
ArrayList<Integer> list=new ArrayList<>();
list.add(10);
list.add(20);
list.add(10);
System.out.println(list);
System.out.println(list.get(1));

for(Integer i:list)
System.out.println(i);
list.remove(1);
System.out.println("After removing the 1-index value"+list);
System.out.println("Size of the list"+list.size());
System.out.println("20 is available?::"+list.contains(20));
list.add(20);
System.out.println("20 is available?::"+list.contains(20));
}
}
