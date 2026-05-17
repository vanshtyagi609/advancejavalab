import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "#Vanshtyagi12345"
            );

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute Query
           

            // 6. Close Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("DB Connected");
    }
}