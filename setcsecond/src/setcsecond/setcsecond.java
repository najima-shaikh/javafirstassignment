
package setcsecond;

import java.sql.*;

public class setcsecond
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

            String sql = "INSERT INTO EMPLOYEE VALUES (101, 'Rahul', 25000)";
            st.executeUpdate(sql);

            System.out.println("Record Inserted");

            Savepoint sp = con.setSavepoint();

            String update = "UPDATE EMPLOYEE SET salary = 30000 WHERE empid = 101";
            st.executeUpdate(update);

            System.out.println("Record Updated");

            con.rollback(sp);

            System.out.println("Rollback to Savepoint");

            con.commit();

            System.out.println("Transaction Committed");

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
