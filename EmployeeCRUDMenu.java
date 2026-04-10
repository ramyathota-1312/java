import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUDMenu {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/leaveDB",
            "root",
            "Ramya@2006");

            int choice;

            do {

                System.out.println("\n1. Insert");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch(choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter Name: ");
                        String name = sc.next();

                        System.out.print("Enter Department: ");
                        String dept = sc.next();

                        PreparedStatement ps1 = con.prepareStatement(
                        "insert into employee values(?,?,?)");

                        ps1.setInt(1,id);
                        ps1.setString(2,name);
                        ps1.setString(3,dept);

                        ps1.executeUpdate();
                        System.out.println("Record Inserted");
                        break;


                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                        "select * from employee");

                        System.out.println("\nEmployee Details:");

                        while(rs.next()) {
                            System.out.println(
                            rs.getInt(1)+" "+
                            rs.getString(2)+" "+
                            rs.getString(3));
                        }
                        break;


                    case 3:
                        System.out.print("Enter Employee ID to Update: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter New Department: ");
                        String newDept = sc.next();

                        PreparedStatement ps2 = con.prepareStatement(
                        "update employee set department=? where emp_id=?");

                        ps2.setString(1,newDept);
                        ps2.setInt(2,uid);

                        ps2.executeUpdate();
                        System.out.println("Record Updated");
                        break;


                    case 4:
                        System.out.print("Enter Employee ID to Delete: ");
                        int did = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                        "delete from employee where emp_id=?");

                        ps3.setInt(1,did);

                        ps3.executeUpdate();
                        System.out.println("Record Deleted");
                        break;


                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice");

                }

            } while(choice != 5);

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
