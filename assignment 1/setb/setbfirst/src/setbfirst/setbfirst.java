package setbfirst;



import java.sql.*;
import java.util.Scanner;

public class setbfirst
{
    public static void main(String[] args)
    {
        try
        {
            Scanner sc = new Scanner(System.in);

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu12",
                "postgres",
                ""
            );

            int choice;

            do
            {
                System.out.println("\n1. Insert");
                System.out.println("2. Modify");
                System.out.println("3. Delete");
                System.out.println("4. Search");
                System.out.println("5. View All");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                if(choice == 1)
                {
                    // Insert student

                    System.out.print("Enter Roll No: ");
                    int rollno = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Class: ");
                    String sclass = sc.nextLine();

                    System.out.print("Enter Total Marks: ");
                    int totalmarks = Integer.parseInt(sc.nextLine());

                    String sql = "INSERT INTO STUDENT VALUES (?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, rollno);
                    ps.setString(2, name);
                    ps.setString(3, sclass);
                    ps.setInt(4, totalmarks);

                    ps.executeUpdate();

                    System.out.println("Record Inserted Successfully");
                }

                else if(choice == 2)
                {
                    // Modify student

                    System.out.print("Enter Roll No: ");
                    int rollno = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter New Class: ");
                    String sclass = sc.nextLine();

                    System.out.print("Enter New Total Marks: ");
                    int totalmarks = Integer.parseInt(sc.nextLine());

                    String sql = "UPDATE STUDENT SET name=?, \"class\"=?, totalmarks=? WHERE rollno=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, name);
                    ps.setString(2, sclass);
                    ps.setInt(3, totalmarks);
                    ps.setInt(4, rollno);

                    int result = ps.executeUpdate();

                    if(result > 0)
                        System.out.println("Record Updated Successfully");
                    else
                        System.out.println("Record Not Found");
                }

                else if(choice == 3)
                {
                    // Delete student

                    System.out.print("Enter Roll No: ");
                    int rollno = Integer.parseInt(sc.nextLine());

                    String sql = "DELETE FROM STUDENT WHERE rollno=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, rollno);

                    int result = ps.executeUpdate();

                    if(result > 0)
                        System.out.println("Record Deleted Successfully");
                    else
                        System.out.println("Record Not Found");
                }

                else if(choice == 4)
                {
                    // Search student

                    System.out.print("Enter Roll No: ");
                    int rollno = Integer.parseInt(sc.nextLine());

                    String sql = "SELECT * FROM STUDENT WHERE rollno=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, rollno);

                    ResultSet rs = ps.executeQuery();

                    if(rs.next())
                    {
                        System.out.println("Roll No: " + rs.getInt("rollno"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Class: " + rs.getString("class"));
                        System.out.println("Total Marks: " + rs.getInt("totalmarks"));
                    }
                    else
                    {
                        System.out.println("Record Not Found");
                    }
                }

                else if(choice == 5)
                {
                    // View all students

                    String sql = "SELECT * FROM STUDENT";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery();

                    while(rs.next())
                    {
                        System.out.println("Roll No: " + rs.getInt("rollno"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Class: " + rs.getString("class"));
                        System.out.println("Total Marks: " + rs.getInt("totalmarks"));

                        System.out.println("----------------------");
                    }
                }

                else if(choice == 6)
                {
                    System.out.println("Exiting Program");
                }

                else
                {
                    System.out.println("Invalid Choice");
                }

            } while(choice != 6);

            con.close();
            sc.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
