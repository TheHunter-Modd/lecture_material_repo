import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class home extends JFrame implements ActionListener {
    JButton admin, student;

    home(){

        getContentPane().setBackground(new Color(243,225,255));
        setTitle("Home");

        JLabel heading = new JLabel("HOME");
        heading.setBounds(500,100,500,50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        admin = new JButton("ADMIN LOGIN");
        admin.setBounds(450,250,150,30);
        admin.setBackground(Color.black);
        admin.setForeground(Color.white);
        admin.addActionListener(this);
        add(admin);

        student = new JButton("STUDENT LOGIN");
        student.setBounds(450,300,150,30);
        student.setBackground(Color.black);
        student.setForeground(Color.white);
        student.addActionListener(this);
        add(student);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == admin) {
            setVisible(false);
            new Admin_login();
        } else if (e.getSource() == student) {
            setVisible(false);
            new Student_login();
        }
    }


    public static void main(String[] args) {
        new home();
    }
}
