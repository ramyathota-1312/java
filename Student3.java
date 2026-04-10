class Student3 { 

void displaypersonaldetails(){ 

String name = "Ramya"; 

int age = 19; 

String gender = "Female"; 

String place ="Guntur"; 

System.out.println("Name:"+name); 

System.out.println("Age:"+age); 

System.out.println("Gender:"+gender); 

} 

void displayqualifications(){ 

String college="Aditya"; 

String degree ="B.Tech"; 

System.out.println("College:"+college); 

System.out.println("Degree:"+degree); 

} 

public static void main(String[] args){ 

Student p = new Student(); 

p.displaypersonaldetails(); 

p.displayqualifications(); 

} 

}