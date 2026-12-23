package setafourthd;


import java.sql.*;

public class setfourthd
{
    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu1",
                "postgres",
                ""
            );

            int choice = Integer.parseInt(args[0]);

            if(choice == 1)
            {
                // Insert record

                int rollno = Integer.parseInt(args[1]);
                String name = args[2];
                float percentage = Float.parseFloat(args[3]);

                String sql = "INSERT INTO student VALUES (?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, rollno);
                ps.setString(2, name);
                ps.setFloat(3, percentage);

                ps.executeUpdate();

                System.out.println("Record Inserted Successfully");
            }
            else if(choice == 2)
            {
                // Update percentage

                int rollno = Integer.parseInt(args[1]);
                float percentage = Float.parseFloat(args[2]);

                String sql = "UPDATE STUDENT SET percentage = ? WHERE rollno = ?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setFloat(1, percentage);
                ps.setInt(2, rollno);

                int result = ps.executeUpdate();

                if(result > 0)
                    System.out.println("Record Updated Successfully");
                else
                    System.out.println("Record Not Found");
            }
            else if(choice == 3)
            {
                // Delete record

                int rollno = Integer.parseInt(args[1]);

                String sql = "DELETE FROM STUDENT WHERE rollno = ?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, rollno);

                int result = ps.executeUpdate();

                if(result > 0)
                    System.out.println("Record Deleted Successfully");
                else
                    System.out.println("Record Not Found");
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
