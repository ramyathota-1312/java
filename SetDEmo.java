import java.util.*;
class SetDemo
{
public static void main(String args[])
{
HashSet<Integer> set=new HashSet<>();
set.add(10);
set.add(20);
set.add(10);
System.out.println(set);
//System.out.println(set.get(1));

for(Integer i:set)
System.out.println(i);
set.remove(1);
System.out.println("After removing the 1-index value"+set);
System.out.println("Size of the list"+set.size());
System.out.println("20 is available?::"+set.contains(20));
set.add(20);
System.out.println("20 is available?::"+set.contains(20));
}
}
