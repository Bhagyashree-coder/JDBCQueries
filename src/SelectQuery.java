import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectQuery {
    public static void main(String[] args) {

        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "24122005";

        try {
            // 1. Register Driver
            Class.forName(oracleDriver);

            // 2. Create Connection
            Connection con = DriverManager.getConnection(oracleUrl, userName, password);

            //3.  Create Statement
            PreparedStatement stmt = con.prepareStatement
                    ("select * from Student");

            //4.  Execute Statement
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                System.out.print(rs.getInt("id") + "\t");
                System.out.print(rs.getString("name") + "\t");
                System.out.print(rs.getString("age") + "\n");
            }

            //5.  Close Connection
            con.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
