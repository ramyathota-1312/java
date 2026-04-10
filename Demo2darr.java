import java.util.*;
class Demo2darr
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter no of rows");
int r=sc.nextInt();
System.out.println("Enter no of cols");
int c=sc.nextInt();

//entering array values
System.out.println("Enter 2d array values");
int [][] a=new int[r][c];

//reading values
for(int i=0;i<r;i++)
    for(int j=0;j<c;j++)
a[i][j]=sc.nextInt();


System.out.println("array values");


for(int i=0;i<r;i++){
    for(int j=0;j<c;j++)
    System.out.println(a[i][j]+" ");
System.out.println(" ");
}
}
}