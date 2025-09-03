import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Student_signUp extends JFrame implements ActionListener {


    JTextField username;
    JPasswordField password, confirmPassword;
    JButton back, submit, exitBtn;


    Student_signUp(){

        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Student Sign-Up");

        JLabel heading = new JLabel("STUDENT SIGN-UP");
        heading.setBounds(450,50,500,50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);


        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(400, 150, 100, 30);
        add(usernameLabel);

        username = new JTextField();
        username.setBounds(500, 150, 200, 30);
        add(username);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(400, 200, 100, 30);
        add(passwordLabel);

        password = new JPasswordField();
        password.setBounds(500, 200, 200, 30);
        add(password);

        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(360, 250, 130, 30);
        add(confirmPasswordLabel);

        confirmPassword = new JPasswordField();
        confirmPassword.setBounds(500, 250, 200, 30);
        add(confirmPassword);


        submit = new JButton("SUBMIT");
        submit.setBounds(400, 340, 250, 40);
        submit.setBackground(Color.RED);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        back = new JButton("BACK");
        back.setBounds(20,20,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(985,20,100,30);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.addActionListener(this);
        add(exitBtn);




        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == exitBtn) {
            dispose();
            System.exit(90);
        } else if (e.getSource() == back) {
            setVisible(false);
            new Student_login();
        }

        String user = username.getText();
        String pass = new String(password.getPassword());
        String confirm = new String(confirmPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        if (!pass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "❌ Passwords do not match.");
            return;
        }

        try {
            conn conn = new conn();
            String query = "INSERT INTO student_login (username, password) VALUES (?, ?)";
            PreparedStatement pst = conn.connection.prepareStatement(query);
            pst.setString(1, user);
            pst.setString(2, pass);

            int inserted = pst.executeUpdate();
            if (inserted > 0) {
                JOptionPane.showMessageDialog(this, "✅ Student registered successfully!");
                dispose();
                new Admin_login();
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Registration failed.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Student_signUp();
    }
}
