import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class rmvMaterial extends JFrame implements ActionListener {


    JTable table;
    DefaultTableModel model;
    JButton backBtn, deleteBtn;
    String username;

    public rmvMaterial(String username) {
        this.username = username;

        setTitle("Remove Materials");
        getContentPane().setBackground(new Color(243, 225, 255));
        setLayout(null);

        JLabel heading = new JLabel("Remove Lecture Materials");
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        heading.setBounds(380, 20, 400, 40);
        add(heading);


        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Title", "Course Code", "Department", "Level", "Description"});
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 80, 1000, 400);
        add(scrollPane);


        backBtn = new JButton("BACK");
        backBtn.setBounds(300, 500, 150, 40);
        backBtn.addActionListener(this);
        add(backBtn);


        deleteBtn = new JButton("REMOVE SELECTED");
        deleteBtn.setBounds(550, 500, 200, 40);
        deleteBtn.setBackground(Color.RED);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        fetchData();

        setSize(1120, 630);
        setLocation(125, 75);
        setVisible(true);
    }

    private void fetchData() {
        try {
            conn conn = new conn();
            String query = "SELECT id, title, course_code, department, level, description FROM materials";
            ResultSet rs = conn.statement.executeQuery(query);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("course_code"),
                        rs.getString("department"),
                        rs.getString("level"),
                        rs.getString("description")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load materials.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            setVisible(false);
            new admin_main(username);
        } else if (e.getSource() == deleteBtn) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a material to delete.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this material?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    int id = (int) model.getValueAt(selectedRow, 0);
                    conn c = new conn();
                    String deleteQuery = "DELETE FROM materials WHERE id = " + id;
                    int rowsAffected = c.statement.executeUpdate(deleteQuery);

                    if (rowsAffected > 0) {
                        model.removeRow(selectedRow);
                        JOptionPane.showMessageDialog(this, "Material removed successfully.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to delete material.");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error while deleting.");
                }
            }
        }
    }

    public static void main(String[] args) {
        new rmvMaterial("admin");
    }
}