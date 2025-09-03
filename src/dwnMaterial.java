import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.ResultSet;

public class dwnMaterial extends JFrame  implements ActionListener {

    JTable table;
    JButton downloadBtn, backBtn;
    DefaultTableModel model;
    String role;
    String username;

    dwnMaterial(String role, String username){
        this.role = role;
        this.username = username;

        setTitle("Download Materials");
        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel heading = new JLabel("Available Lecture Materials");
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        heading.setBounds(380, 20, 400, 40);
        add(heading);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Title", "Course Code", "Department", "Level", "Description", "File Path"});
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 80, 1000, 400);
        add(scrollPane);

        downloadBtn = new JButton("Download Selected");
        downloadBtn.setBounds(300, 500, 200, 40);
        downloadBtn.addActionListener(this);
        add(downloadBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(600, 500, 200, 40);
        backBtn.addActionListener(this);
        add(backBtn);

        fetchData();



        setSize(1120, 630);
        setLocation(125, 75);
        setLayout(null);
        setVisible(true);

    }
    public void fetchData(){
        try {
            conn c = new conn();
            String query = "SELECT * FROM materials";
            ResultSet rs = c.statement.executeQuery(query);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("course_code"),
                        rs.getString("department"),
                        rs.getString("level"),
                        rs.getString("description"),
                        rs.getString("file_path")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to fetch data.");
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            setVisible(false);
            if ("admin".equalsIgnoreCase(role)) {
                new admin_main(username);
            } else {
                new student_main(username);
            }
        } else if (e.getSource() == downloadBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a material to download.");
                return;
            }

            String filePath = (String) model.getValueAt(selectedRow, 6); // file_path column

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new File(new File(filePath).getName()));
            int result = fileChooser.showSaveDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                File dest = fileChooser.getSelectedFile();
                try (FileInputStream in = new FileInputStream(filePath);
                     FileOutputStream out = new FileOutputStream(dest)) {

                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = in.read(buffer)) > 0) {
                        out.write(buffer, 0, length);
                    }

                    JOptionPane.showMessageDialog(this, "File downloaded successfully!");

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Download failed.");
                }
            }
        }
    }

    public static void main(String[] args) {
        new dwnMaterial("admin","admin11");
    }
}
