package setathirdc;


import java.sql.*;

public class setathird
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

            String sql = "SELECT * FROM student";

            ResultSet rs = st.executeQuery(sql);

            while(rs.next())
            {
                System.out.println("Roll No: " + rs.getInt("rollno"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Percentage: " + rs.getFloat("percentage"));

                System.out.println("--------------------");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
