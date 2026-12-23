package studentinsertduringrunconfiguration;



import java.sql.*;

public class stu
{
    public static void main(String[] args)
    {
        try
        {
            // Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu",
                "postgres",
                ""
            );

            // Accept values from Run Configurations
            int id = Integer.parseInt(args[0]);
            String name = args[1];
            int age = Integer.parseInt(args[2]);

            // Create SQL query
            String sql = "INSERT INTO student VALUES (?, ?, ?)";

            // Prepare statement
            PreparedStatement ps = con.prepareStatement(sql);

            // Insert values
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            // Execute query
            ps.executeUpdate();

            System.out.println("Record Inserted Successfully");

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
