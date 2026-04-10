class Example
{
int rollno;
String name;

void display()
{
System.out.println("Welcome to class Method");
System.out.println("Roll no is:"+rollno);
}
}
class Student
{
public static void main(String[] args)
{
Example e1=new Example();
e1.rollno=21;
e1.name="Sri";
e1.display();
}
}