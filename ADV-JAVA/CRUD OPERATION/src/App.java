//WAP to Create DB, Create Table, Insert Tables, Update a Row, Delete a Row, Show Table Data:

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "#Vanshtyagi12345";

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to MySQL Server (no database yet)
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            // 3. Create Database
            String createDB = "CREATE DATABASE IF NOT EXISTS college";
            stmt.executeUpdate(createDB);
            System.out.println("Database created successfully");

            // 4. Use Database
            stmt.execute("USE college");

            // 5. Create Table
            String createTable =
                    "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "marks INT)";
            stmt.executeUpdate(createTable);
            System.out.println("Table created successfully");

            // 6. Insert Records
            String insert1 = "INSERT INTO student VALUES (1, 'Rahul', 85)";
            String insert2 = "INSERT INTO student VALUES (2, 'Anjali', 90)";
            String insert3 = "INSERT INTO student VALUES (3, 'Aman', 78)";
            String insert4 = "INSERT INTO student VALUES (4, 'Veer', 70)";

            stmt.executeUpdate(insert1);
            stmt.executeUpdate(insert2);
            stmt.executeUpdate(insert3);
            stmt.executeUpdate(insert4);

            System.out.println("Records inserted successfully");

            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            System.out.println("\nID  Name    Marks");
            System.out.println("-------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                        rs.getString("name") + "   " +
                        rs.getInt("marks")
                );
            }

            String update3 = "UPDATE student SET marks = 80 WHERE id = 3";
            stmt.executeUpdate(update3);

            System.out.println("Records updated successfully \n Updated Data:");

            // 7. Fetch and Display Data
            rs = stmt.executeQuery("SELECT * FROM student");

            System.out.println("\nID  Name    Marks");
            System.out.println("-------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                        rs.getString("name") + "   " +
                        rs.getInt("marks")
                );
            }

            String delete4 = "DELETE FROM student WHERE id = 4";
            stmt.executeUpdate(delete4);
            System.out.println("Record deleted successfully \n Data after Deletion:");
            rs = stmt.executeQuery("SELECT * FROM student");
            System.out.println("\nID  Name    Marks");
            System.out.println("-------------------");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                        rs.getString("name") + "   " +
                        rs.getInt("marks")
                );
            }

            // 8. Close Resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}