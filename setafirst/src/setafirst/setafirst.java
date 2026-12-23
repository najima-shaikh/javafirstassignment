package setafirst;




import java.sql.\*;

public class setafirst

{

  public static void main(String[] args)

 {

&#x20;       try

&#x20;       {

&#x20;           Connection con = DriverManager.*getConnection*(

&#x20;               "jdbc:postgresql://localhost:5432/stu",

&#x20;               "postgres",

&#x20;               ""

&#x20;           );

&#x20;           Statement st = con.createStatement();

&#x20;           int n = Integer.*parseInt*(args[0]);

&#x20;           int j = 1;

&#x20;           for(int i = 1; i <= n; i++)

&#x20;           {

&#x20;               int rollno = Integer.*parseInt*(args[j++]);

&#x20;               String name = args[j++];

&#x20;               float percentage = Float.*parseFloat*(args[j++]);

&#x20;               String sql = "INSERT INTO STUDENT VALUES ("

&#x20;                   \+ rollno + ", '" + name + "', " + percentage + ")";

&#x20;               st.executeUpdate(sql);

&#x20;           }

&#x20;           System.***out***.println(n + " Records Inserted Successfully");

&#x20;           con.close();

&#x20;       }

&#x20;       catch(Exception e)

&#x20;       {

&#x20;           System.***out***.println(e);

&#x20;       }

&#x20;   }

}
