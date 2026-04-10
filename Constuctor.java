class Constructor
{
String name;
int rollno;
String qualification;
Constructor()
{
name = "none";
rollno=449;
qualification="B.tech";
}
Constructor(String n , int r)
{
name=n;
rollno=r;
qualification="not assigned";
}
void display()
{
System.out.println("Name: "+name);
System.out.println("Rollno: "+rollno);
System.out.println("qualification: "+qualification);
}
public static void main(String args[])
{
Constructor c1=new Constructor();
Constructor c2=new Constructor("Ramya",449);
c1.display();
c2.display();
}
}