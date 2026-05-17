import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class App extends JFrame implements ActionListener {

    JTextField txtName, txtAddress, txtRoll, txtphoneno;
    JButton btnInsert, btnEdit, btnDelete;

    String url = "jdbc:mysql://localhost:3306/studentdb";
    String user = "root";
    String password = "#Vanshtyagi12345";

    Connection con;

    public App() {

        connectDB();

        setTitle("Student Data");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Student Data");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(170, 30, 200, 30);
        add(title);

        JLabel Roll = new JLabel("Roll No:");
        Roll.setBounds(100, 100, 120, 25);
        add(Roll);

        JLabel Name = new JLabel("Name:");
        Name.setBounds(100, 140, 120, 25);
        add(Name);

        JLabel phoneno = new JLabel("phoneno:");
        phoneno.setBounds(100, 180, 120, 25);
        add(phoneno);

        JLabel Address = new JLabel("Address:");
        Address.setBounds(100, 220, 120, 25);
        add(Address);

        txtRoll = new JTextField();
        txtRoll.setBounds(230, 100, 150, 25);
        add(txtRoll);

        txtName = new JTextField();
        txtName.setBounds(230, 140, 150, 25);
        add(txtName);

        txtphoneno = new JTextField();
        txtphoneno.setBounds(230, 180, 150, 25);
        add(txtphoneno);

        txtAddress = new JTextField();
        txtAddress.setBounds(230, 220, 150, 25);
        add(txtAddress);

        btnInsert = new JButton("Insert");
        btnInsert.setBounds(80, 300, 100, 35);
        add(btnInsert);

        btnEdit = new JButton("Update");
        btnEdit.setBounds(200, 300, 100, 35);
        add(btnEdit);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(320, 300, 100, 35);
        add(btnDelete);

        btnInsert.addActionListener(this);
        btnEdit.addActionListener(this);
        btnDelete.addActionListener(this);

        setVisible(true);
    }

    public void connectDB() {
        try {
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public void clearFields() {
        txtRoll.setText("");
        txtName.setText("");
        txtphoneno.setText("");
        txtAddress.setText("");
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnInsert) {

            try {
                String query = "INSERT INTO studentdb (rollno, name, phoneno, address) VALUES (?, ?, ?, ?)";

                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(txtRoll.getText()));
                pst.setString(2, txtName.getText());
                pst.setString(3, txtphoneno.getText());
                pst.setString(4, txtAddress.getText());

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Inserted Successfully");
                clearFields();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }

        if (e.getSource() == btnEdit) {

            try {
                String query = "UPDATE studentdb SET name=?, contact=?, address=? WHERE roll=?";

                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, txtName.getText());
                pst.setString(2, txtphoneno.getText());
                pst.setString(3, txtAddress.getText());
                pst.setInt(4, Integer.parseInt(txtRoll.getText()));

                int rows = pst.executeUpdate();

                if (rows > 0)
                    JOptionPane.showMessageDialog(this, "Record Updated Successfully");
                else
                    JOptionPane.showMessageDialog(this, "Roll No Not Found");

                clearFields();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }

        if (e.getSource() == btnDelete) {

            try {
                String query = "DELETE FROM studentdb WHERE roll=?";

                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(txtRoll.getText()));

                int rows = pst.executeUpdate();

                if (rows > 0)
                    JOptionPane.showMessageDialog(this, "Record Deleted Successfully");
                else
                    JOptionPane.showMessageDialog(this, "Roll No Not Found");

                clearFields();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new App();
    }
}
