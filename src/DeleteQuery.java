import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteQuery {
    public static void main(String[] args) {

        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "24122005";

        //Takin input from user.
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter id : ");
        int id  = scan.nextInt();



        try {
            // 1. Register Driver
            Class.forName(oracleDriver);

            // 2. Create Connection
            Connection con = DriverManager.getConnection(oracleUrl, userName, password);

            //3.  Create Statement
            PreparedStatement stmt = con.prepareStatement
                    ("delete from Student where id=? ");
            stmt.setInt(1,id);



            //4.  Execute Statement
            int  count = stmt.executeUpdate();

            //5.  Checking Deletion Confirmation
            if(count>0)
            {
                System.out.println("Deletion Successful");
            }
            else {
                System.out.println("Deletion Unsuccessful");
            }



            //5.  Close Connection
            con.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
