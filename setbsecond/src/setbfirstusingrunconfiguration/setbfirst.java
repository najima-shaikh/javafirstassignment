package setbfirstusingrunconfiguration;


import java.sql.*;

public class setbfirst
{
    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu12",
                "postgres",
                ""
            );

            int choice = Integer.parseInt(args[0]);

            if(choice == 1)
            {
                // Insert

                int rollno = Integer.parseInt(args[1]);
                String name = args[2];
                String sclass = args[3];
                int marks = Integer.parseInt(args[4]);

                String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, rollno);
                ps.setString(2, name);
                ps.setString(3, sclass);
                ps.setInt(4, marks);

                ps.executeUpdate();

                System.out.println("Record Inserted Successfully");
            }

            else if(choice == 2)
            {
                // Modify

                int rollno = Integer.parseInt(args[1]);
                String name = args[2];
                String sclass = args[3];
                int marks = Integer.parseInt(args[4]);

                String sql = "UPDATE student SET name=?, \"class\"=?, totalmarks=? WHERE rollno=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name);
                ps.setString(2, sclass);
                ps.setInt(3, marks);
                ps.setInt(4, rollno);

                int r = ps.executeUpdate();

                if(r > 0)
                    System.out.println("Record Updated Successfully");
                else
                    System.out.println("Record Not Found");
            }

            else if(choice == 3)
            {
                // Delete

                int rollno = Integer.parseInt(args[1]);

                String sql = "DELETE FROM student WHERE rollno=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, rollno);

                int r = ps.executeUpdate();

                if(r > 0)
                    System.out.println("Record Deleted Successfully");
                else
                    System.out.println("Record Not Found");
            }

            else if(choice == 4)
            {
                // Search

                int rollno = Integer.parseInt(args[1]);

                String sql = "SELECT * FROM student WHERE rollno=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, rollno);

                ResultSet rs = ps.executeQuery();

                if(rs.next())
                {
                    System.out.println("Roll No: " + rs.getInt(1));
                    System.out.println("Name: " + rs.getString(2));
                    System.out.println("Class: " + rs.getString(3));
                    System.out.println("Total Marks: " + rs.getInt(4));
                }
                else
                    System.out.println("Record Not Found");
            }

            else if(choice == 5)
            {
                // View All

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student"
                );

                ResultSet rs = ps.executeQuery();

                while(rs.next())
                {
                    System.out.println("Roll No: " + rs.getInt(1));
                    System.out.println("Name: " + rs.getString(2));
                    System.out.println("Class: " + rs.getString(3));
                    System.out.println("Total Marks: " + rs.getInt(4));

                    System.out.println("------------------");
                }
            }

            else if(choice == 6)
            {
                System.out.println("Exit");
            }

            else
            {
                System.out.println("Invalid Choice");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
