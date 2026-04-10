import java.util.*;
class array
{
public static void main(String args[])
{
//Prompting user to enter of elements
System.out.println("Enter no.of elements");
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();

//Entering array values
System.out.println("Enter 1D array values");
int[]a=new int[n];
for(int i=0;i<n;i++)
a[i]=sc.nextInt();

System.out.println("array values are");
for(int j:a)
System.out.println(j);
}
}