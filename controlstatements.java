import java.util.*;
class Control
{
public static void main(String args[])
{
//prompting user value
System.out.println("Enter any number:");
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
//check even or odd
if(n%2==0)
System.out.println("Even");
else
System.out.println("Odd");
}
}