package setasecondb;


import java.sql.*;

public class setasecond
{
    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/employee",
                "postgres",
                ""
            );

            int empid = Integer.parseInt(args[0]);

            String sql = "SELECT * FROM emp WHERE empid = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empid);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                System.out.println("Employee ID: " + rs.getInt("empid"));
                System.out.println("Employee Name: " + rs.getString("ename"));
                System.out.println("Salary: " + rs.getFloat("salary"));
                System.out.println("Department: " + rs.getString("dept"));
            }
            else
            {
                System.out.println("Employee Not Found");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
