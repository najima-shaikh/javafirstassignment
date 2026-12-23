package setafirst;




import java.sql.*;

public class setafirst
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

            int n = Integer.parseInt(args[0]);
            int j = 1;

            for(int i = 1; i <= n; i++)
            {
                int rollno = Integer.parseInt(args[j++]);
                String name = args[j++];
                float percentage = Float.parseFloat(args[j++]);

                String sql = "INSERT INTO STUDENT VALUES ("
                    + rollno + ", '" + name + "', " + percentage + ")";

                st.executeUpdate(sql);
            }

            System.out.println(n + " Records Inserted Successfully");

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
