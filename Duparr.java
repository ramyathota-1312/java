import java.util.Scanner;
public class Duparr
{
public static void main(String [] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter no.of elements");
int n=sc.nextInt();
int [] arr=new int[n];
int [] brr=new int[n];
System.out.println("Enter array elements");
for(int i=0;i<n;i++)
{
arr[i]=sc.nextInt();
}
System.out.println("Given elements are:");
for(int i=0;i<n;i++){
System.out.println(arr[i]+" ");
}
int newsize=0;
for(int i=0;i<n;i++){
Boolean isDup=false;
for(int j=0;j<newsize;j++){
if(arr[i]==brr[j]){
isDup=true;
break;}
}
if(!isDup){
brr[newsize]=arr[i];
newsize++;}
}
System.out.println("Given elements after removing duplicates :");
for(int i=0;i<n;i++){
System.out.println(brr[i]+" ");
}

}
}