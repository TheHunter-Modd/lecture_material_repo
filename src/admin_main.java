import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin_main extends JFrame implements ActionListener {
    String username;

    JButton uploadBtn, downloadBtn, removeBtn, logoutBtn;

    public admin_main(String username){

        this.username = username;

        setTitle("Admin Dashboard");

        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel label = new JLabel("Welcome to the Admin Dashboard");
        label.setFont(new Font("Serif", Font.BOLD, 30));
        label.setForeground(Color.BLACK);
        label.setBounds(350, 100, 500, 50);
        add(label);

        uploadBtn = new JButton("UPLOAD MATERIAL");
        uploadBtn.setBounds(400, 150, 250, 40);
        uploadBtn.addActionListener(this);
        add(uploadBtn);

        downloadBtn = new JButton("DOWNLOAD MATERIAL");
        downloadBtn.setBounds(400, 210, 250, 40);
        downloadBtn.addActionListener(this);
        add(downloadBtn);

        removeBtn = new JButton("REMOVE MATERIAL");
        removeBtn.setBounds(400, 270, 250, 40);
        removeBtn.addActionListener(this);
        add(removeBtn);

        logoutBtn = new JButton("LOG OUT");
        logoutBtn.setBounds(400, 340, 250, 40);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(this);
        add(logoutBtn);



        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == uploadBtn) {
            new MaterialUploadFile("admin", username);
            setVisible(false);
        } else if (e.getSource() == downloadBtn) {
            new dwnMaterial("admin", username);
            setVisible(false);
        } else if (e.getSource() == removeBtn) {
            new rmvMaterial("admin");
            setVisible(false);
        } else if (e.getSource() == logoutBtn) {
            new Admin_login();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new admin_main("admin1");
    }
}
