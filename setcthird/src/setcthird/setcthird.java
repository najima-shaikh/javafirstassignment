
package setcthird;

import java.sql.*;

public class setcthird
{
    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stu",
                "postgres",
                ""
            );

            Statement st = con.createStatement();

            // Display all distinct names
            System.out.println("Distinct Names:");

            String sql1 = "SELECT empname AS name FROM EMP " +
                          "UNION " +
                          "SELECT invname AS name FROM INVESTOR";

            ResultSet rs = st.executeQuery(sql1);

            while(rs.next())
            {
                System.out.println(rs.getString("name"));
            }

            // Employees who are not investors
            System.out.println("\nEmployees who are not Investors:");

            String sql2 = "SELECT empname FROM EMP " +
                          "WHERE empname NOT IN " +
                          "(SELECT invname FROM INVESTOR)";

            ResultSet rs1 = st.executeQuery(sql2);

            while(rs1.next())
            {
                System.out.println(rs1.getString("empname"));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
