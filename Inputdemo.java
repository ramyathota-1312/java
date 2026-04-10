import java.io.*;
import java.util.*;

public class Inputdemo
{
public static void main(String[] args)
{
/*1.Using Scanner Class*/
Scanner sc= new Scanner(System.in);
System.out.println("Using Scanner:");
System.out.println("Enter your name:");
String name=sc.nextLine();

System.out.println("Enter your age:");
int age=sc.nextInt();
sc.nextLine();//consume leftover newline

System.out.println("Name:"+name+",Age:"+age);
System.out.println();
}
}