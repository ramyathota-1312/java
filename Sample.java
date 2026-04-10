class Sample
{
final int x=100;
void show()
{
x=200;
System.out.println("X value is:"+x);
}
public static void main(String args[])
{
Sample obj=new Sample();
obj.show();
}
}