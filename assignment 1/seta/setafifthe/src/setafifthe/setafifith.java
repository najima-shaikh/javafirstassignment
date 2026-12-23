package setafifthe;




import java.sql.*;

public class setafifith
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

            DatabaseMetaData dm = con.getMetaData();

            // Display database product name
            System.out.println("Database Product Name: "
                + dm.getDatabaseProductName());

            // Display driver name
            System.out.println("Driver Name: "
                + dm.getDriverName());

            // Display all tables
            System.out.println("Tables in Database:");

            ResultSet rs = dm.getTables(
                null, "public", "%", new String[]{"TABLE"}
            );

            while(rs.next())
            {
                System.out.println(rs.getString("TABLE_NAME"));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
