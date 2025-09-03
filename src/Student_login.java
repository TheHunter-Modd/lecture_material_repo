import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Student_login extends JFrame implements ActionListener {
    JTextField tusername;
    JPasswordField tpassword;
    JButton login, signupBtn, back, exitBtn;

    Student_login(){


        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Student Login");

        JLabel heading = new JLabel("STUDENT LOGIN");
        heading.setBounds(450,50,500,50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(400, 150, 100, 30);
        add(usernameLabel);

        tusername = new JTextField();
        tusername.setBounds(500, 150, 200, 30);
        add(tusername);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(400, 200, 100, 30);
        add(passwordLabel);

        tpassword = new JPasswordField();
        tpassword.setBounds(500, 200, 200, 30);
        add(tpassword);

        login = new JButton("LOGIN");
        login.setBounds(500, 250, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(400, 340, 250, 40);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.addActionListener(this);
        add(exitBtn);

        back = new JButton("BACK");
        back.setBounds(20,20,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);


        signupBtn = new JButton("SIGN UP");
        signupBtn.setBounds(985,20,100,30);
        signupBtn.setBackground(Color.BLACK);
        signupBtn.setForeground(Color.WHITE);
        signupBtn.addActionListener(this);
        add(signupBtn);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            setVisible(false);
            new home();
        } else if (e.getSource() == login) {
            String username = this.tusername.getText();
            String password = new String(this.tpassword.getPassword());

            try {
                conn conn = new conn();
                String query = "SELECT * FROM student_login WHERE username = '" + username + "' AND password = '" + password + "'";
                ResultSet rs = conn.statement.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    String uname = this.tusername.getText();
                    new student_main(uname);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error occurred.");
            }
    }else if (e.getSource() == exitBtn) {
            dispose();
            System.exit(90);
        }        if (e.getSource() == signupBtn) {
            setVisible(false);
            new Student_signUp();
        }
    }

    public static void main(String[] args) {
        new Student_login();
    }
}
