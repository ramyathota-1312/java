import java.util.*;
class ListDemo1
{
public static void main(String args[])
{
ArrayList<String> names=new ArrayList<>();
names.add("Ramya");
names.add("Mounika");
names.add("Arun");
System.out.println("Student names:"names);
System.out.println("First student:"names.get(0));

for(String name:names)
System.out.println(names);
names.remove("Arun");
System.out.println("After removing the 1-index value"+names);
System.out.println("Total Students:"+names.size());
System.out.println("Arun is available?::"+names.contains("Arun"));
names.add("Arun");
System.out.println("Arun is available?::"+names.contains("Arun"));
}
}
