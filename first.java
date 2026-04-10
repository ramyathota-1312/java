class first
{
void show()
{
System.out.println("Hello..from super class");
}
}
class second extends first
{
void display()
{
System.out.println("Hello...from sub class");
}
}
 class inheritance
{
public static void main(String args[])
{
second s1=new second();
s1.display();
s1.show();
}
}