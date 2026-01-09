import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertQuery {
    public static void main(String[] args) {


        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleUrl = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "24122005";

        //Taking input from user.
        Scanner scan=new Scanner(System.in);

        System.out.println("Enter id : ");
        int id  = scan.nextInt();

        System.out.println("Enter name : ");
        String name = scan.next();

        System.out.println("Enter age : ");
        int age  = scan.nextInt();



        try {
            // 1. Register Driver
            Class.forName(oracleDriver);

            // 2. Create Connection
            Connection con = DriverManager.getConnection(oracleUrl, userName, password);

            //3.  Create Statement
            PreparedStatement stmt = con.prepareStatement
                    ("insert into Student values (?,?,?)");
            stmt.setInt(1,id);
            stmt.setString(2,name);
            stmt.setInt(3,age);

            //4.  Execute Statement
            int  count = stmt.executeUpdate();

            //5.  Checking Insertion Confirmation
            if(count>0)
            {
                System.out.println("Insertion Successful");
            }
            else {
                System.out.println("Insertion  Unsuccessful");
            }



            //5.  Close Connection
            con.close();


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

