package setasixthf;




import java.sql.*;

public class setasixth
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

            ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");

            ResultSetMetaData rm = rs.getMetaData();

            int count = rm.getColumnCount();

            for(int i = 1; i <= count; i++)
            {
                System.out.println("Column Name: "
                    + rm.getColumnName(i));

                System.out.println("Data Type: "
                    + rm.getColumnTypeName(i));

                System.out.println("Table Name: "
                    + rm.getTableName(i));

                System.out.println("-------------------");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
