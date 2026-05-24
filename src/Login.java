import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField user;
    JPasswordField pass;
    JButton login;

    public Login() {
        setTitle("Online Exam Login");
        setSize(300,200);
        setLayout(null);

        JLabel l1 = new JLabel("Username");
        l1.setBounds(20,30,80,25);
        add(l1);

        user = new JTextField();
        user.setBounds(100,30,150,25);
        add(user);

        JLabel l2 = new JLabel("Password");
        l2.setBounds(20,70,80,25);
        add(l2);

        pass = new JPasswordField();
        pass.setBounds(100,70,150,25);
        add(pass);

        login = new JButton("Login");
        login.setBounds(100,110,100,30);
        login.addActionListener(this);
        add(login);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );
            ps.setString(1, user.getText());
            ps.setString(2, new String(pass.getPassword()));
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                new Exam();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}