class Demo
{
void add(int a, int b)
{
System.out.println("Addition of two numbers is:"+(a+b));
}
void add(int a, int b, int c)
{
System.out.println("Addition of three numbers is:"+(a+b+c));
}
void add(double a, double b)
{
System.out.println("Addition of two numbers is:"+(a+b));
}
public static void main(String[] args)
{
Demo obj=new Demo();
obj.add(10,20);
obj.add(10,20,30);
obj.add(30.25,29.67);
}
}