import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateQuery {
    public static void main(String[] args) {

        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "24122005";

       //Taking input from user
        Scanner scan=new Scanner(System.in)
                ;
        System.out.println("Enter id : ");
        int id  = scan.nextInt();



        System.out.println("Enter marks : ");
        int marks  = scan.nextInt();



        try {
            // 1. Register Driver
            Class.forName(oracleDriver);

            // 2. Create Connection
            Connection con = DriverManager.getConnection(oracleUrl, userName, password);

            //3.  Create Statement
            PreparedStatement stmt = con.prepareStatement
                    ("update Student set marks=? where id=?");
            stmt.setInt(1,marks);
            stmt.setInt(2,id);


            //4.  Execute Statement
            int  count = stmt.executeUpdate();

            //5.  Checking Updation Confirmation
            if(count>0)
            {
                System.out.println("Updation Successful");
            }
            else {
                System.out.println("Updation Unsuccessful");
            }



            //5.  Close Connection
            con.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}


