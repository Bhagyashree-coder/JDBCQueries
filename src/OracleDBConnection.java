//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.sql.Connection;
import java.sql.DriverManager;

public class OracleDBConnection {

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
            System.out.println("CONNECTION SUCCESSFUL...");

            //3.  Close Connection
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
