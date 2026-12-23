package studentinsert;


import java.sql.*;

public class student
{
    public static void main(String[] args)
    {
        try
        {
            // Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu",
                "postgres",""
              
            );

            // Create SQL query
            String sql = "INSERT INTO student VALUES (?, ?, ?)";

            // Prepare statement
            PreparedStatement ps = con.prepareStatement(sql);

            // Insert values
            ps.setInt(1, 4);
            ps.setString(2, "Neha");
            ps.setInt(3, 22);

            // Execute query
            ps.executeUpdate();

            System.out.println("Record Inserted Successfully");

            // Close connection
            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
