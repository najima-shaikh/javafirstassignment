
package setcfirst;

import java.sql.*;

public class setcfirst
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

            con.setAutoCommit(false);

            Statement st = con.createStatement();

            String sql1 = "INSERT INTO STUDENT VALUES (1, 'Rahul', 85)";
            st.executeUpdate(sql1);

            Savepoint sp = con.setSavepoint();

            String sql2 = "INSERT INTO STUDENT VALUES (2, 'Amit', 92)";
            st.executeUpdate(sql2);

            if(92 == 92)
            {
                con.rollback(sp);
                System.out.println("Second Record Rollback");
            }
            else
            {
                System.out.println("Second Record Committed");
            }

            con.commit();

            System.out.println("Transaction Completed");

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
