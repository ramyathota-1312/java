import java.util.Scanner;
public class MaxMin
{
public static void main(String [] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter no.of elements");
int n=sc.nextInt();
int [] arr=new int[n];
System.out.println("Enter array elements");
for(int i=0;i<n;i++)
{
arr[i]=sc.nextInt();
}
System.out.println("Given elements are:");
for(int i=0;i<n;i++){
System.out.println(arr[i]+" ");
}
int max=arr[0];
int min=arr[0];
for(int i=1;i<n;i++){
if(arr[i]>max){
max=arr[i];}
if(arr[i]<min){
min=arr[i];}
}
System.out.println("Maximum element :"+max);
System.out.println("Minimum element :"+min);
}
}