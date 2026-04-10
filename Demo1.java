final class a
{
void show()
{
System.out.println("this is a method");
}
}
class b extends a
{
void show()
{
System.out.println("Trying to override");
}
}
class Demo1
{
public static void main(String args[])
{
b obj=new b();
obj.show();
}
}