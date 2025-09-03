import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MaterialUploadFile extends JFrame implements ActionListener {

    int frameWidth = 1120;

    JTextField titleField, courseCodeField, deptField, levelField;
    JTextArea descArea;
    JButton chooseFileBtn, uploadBtn, backBtn;
    JLabel fileChosenLabel;
    File selectedFile;

    String role;
    String username;

    MaterialUploadFile(String role, String username){

        this.role = role;
        this.username = username;

        setTitle("Upload Lecture Material");
        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel heading = new JLabel("Upload Lecture Material");
        heading.setFont(new Font("Serif", Font.BOLD, 22));
        heading.setBounds((frameWidth - 300) / 2, 20, 300, 30);
        add(heading);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(360, 80, 100, 30);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(440, 80, 250, 30);
        add(titleField);

        JLabel courseCodeLabel = new JLabel("Course Code:");
        courseCodeLabel.setBounds(360, 130, 100, 30);
        add(courseCodeLabel);

        courseCodeField = new JTextField();
        courseCodeField.setBounds(440, 130, 250, 30);
        add(courseCodeField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(360, 180, 100, 30);
        add(deptLabel);

        deptField = new JTextField();
        deptField.setBounds(440, 180, 250, 30);
        add(deptField);

        JLabel levelLabel = new JLabel("Level:");
        levelLabel.setBounds(360, 230, 100, 30);
        add(levelLabel);

        levelField = new JTextField();
        levelField.setBounds(440, 230, 250, 30);
        add(levelField);

        JLabel descLabel = new JLabel("Description:");
        descLabel.setBounds(360, 280, 100, 30);
        add(descLabel);

        descArea = new JTextArea();
        descArea.setBounds(440, 280, 250, 60);
        add(descArea);

        chooseFileBtn = new JButton("Choose File");
        chooseFileBtn.setBounds(380, 360, 150, 30);
        chooseFileBtn.addActionListener(this);
        add(chooseFileBtn);

        fileChosenLabel = new JLabel("No file selected");
        fileChosenLabel.setBounds(580, 360, 300, 30);
        add(fileChosenLabel);

        uploadBtn = new JButton("Upload");
        uploadBtn.setBounds(460, 420, 150, 40);
        uploadBtn.setBackground(Color.BLACK);
        uploadBtn.setForeground(Color.WHITE);
        uploadBtn.addActionListener(this);
        add(uploadBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(20,20,100,30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == chooseFileBtn) {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFile = fileChooser.getSelectedFile();
                fileChosenLabel.setText(selectedFile.getName());
            }
        } else if (e.getSource() == backBtn) {
            setVisible(false);
            new admin_main(username);
        } else if (e.getSource() == uploadBtn) {

            if (selectedFile == null || titleField.getText().isEmpty() || courseCodeField.getText().isEmpty()
                    || deptField.getText().isEmpty() || levelField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please complete all fields and choose a file.");
                return;
            }

            try {

                File uploadDir = new File("uploads");
                if (!uploadDir.exists()) uploadDir.mkdir();

                String destPath = "uploads/" + selectedFile.getName();
                Files.copy(selectedFile.toPath(), Paths.get(destPath), StandardCopyOption.REPLACE_EXISTING);

                conn conn = new conn();
                String query = "INSERT INTO materials (title, description, course_code, department, level, file_path, uploaded_by, uploader_role) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.connection.prepareStatement(query);
                pst.setString(1, titleField.getText());
                pst.setString(2, descArea.getText());
                pst.setString(3, courseCodeField.getText());
                pst.setString(4, deptField.getText());
                pst.setString(5, levelField.getText());
                pst.setString(6, destPath);
                pst.setString(7, username);
                pst.setString(8, role);

                int inserted = pst.executeUpdate();
                if (inserted > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Upload successful!");
                    dispose(); // Close window
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Upload failed.");
                }

            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "❌ File error: " + ex.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "❌ Database error: " + ex.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        new MaterialUploadFile("admin", "admin1");
    }
}
