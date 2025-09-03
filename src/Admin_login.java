import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;


public class Admin_login extends JFrame implements ActionListener {
    JTextField username;
    JPasswordField password;
    JButton back, login, signupBtn, exitBtn;

    Admin_login(){

        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Admin Login");

        JLabel heading = new JLabel("ADMIN LOGIN");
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

        login = new JButton("LOGIN");
        login.setBounds(480, 250, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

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

        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(400, 340, 250, 40);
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
        if (e.getSource() == back) {
            setVisible(false);
            new home();
        } else if (e.getSource() == login) {
            String username = this.username.getText();
            String password = new String(this.password.getPassword());

            try {
                conn conn = new conn();
                String query = "SELECT * FROM admin_login WHERE username = '" + username + "' AND password = '" + password + "'";
                ResultSet rs = conn.statement.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    String uname = this.username.getText();
                    new admin_main(uname);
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
        }
        if (e.getSource() == signupBtn) {
            setVisible(false);
            new Admin_signUp();
        }
    }


    public static void main(String[] args) {
        new Admin_login();
    }
}
