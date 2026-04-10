class VariableDemo
{
//Instance variable
int instanceVar;
//static variable
static int staticVar=50;
void showVariables()
{
//local variable
int localVar=5;
System.out.println("Local Variable:"+localVar);
System.out.println("Instance Variable:"+instanceVar);
System.out.println("Static Variable:"+staticVar);
}
public static void main(String[] args)
{
 VariableDemo obj1=new VariableDemo();
 VariableDemo obj2=new VariableDemo();
//calling method
obj1.showVariables();
//modifying instance and static variables
obj1.instanceVar=20;
VariableDemo.staticVar=100;
System.out.println("\nAfter modification:");
obj1.showVariables();
obj2.showVariables();
}
}