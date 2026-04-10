import java.util.Scanner;
class Example
{
int rollno;
String name;

void display()
{
System.out.println("Welcome to class Method");
System.out.println("Roll no is:"+rollno);
Scanner sc=new Scanner(System.in);
System.out.print("Enter name:");
String name=sc.nextLine();
System.out.println("Hello" +  name);
System.out.print("Enter age:");
int age=sc.nextInt();
System.out.println("Age:" + age);


}
}
class Student1
{
public static void main(String[]args)
{
Example e1=new Example();
e1.rollno=21;
e1.name="Sri";
e1.display();
}
}