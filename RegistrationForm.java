import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class RegistrationForm extends JFrame {

    // form inputs
    JTextField name, mobile, dob;
    JTextArea address;
    JRadioButton male, female;
    JButton save;

    // table
    JTable table;
    DefaultTableModel model;

    // database connection
    public Connection connect() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost/registrationdb",
                "root",
                ""
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public RegistrationForm() {

        setTitle("Registration Form");
        setSize(750, 450);
        setLayout(null);

        JLabel title = new JLabel("Registration Form");
        title.setBounds(20, 10, 200, 30);
        add(title);

        JLabel n = new JLabel("Name:");
        n.setBounds(20, 60, 100, 25);
        add(n);

        name = new JTextField();
        name.setBounds(100, 60, 150, 25);
        add(name);

        JLabel m = new JLabel("Mobile:");
        m.setBounds(20, 100, 100, 25);
        add(m);

        mobile = new JTextField();
        mobile.setBounds(100, 100, 150, 25);
        add(mobile);

        JLabel g = new JLabel("Gender:");
        g.setBounds(20, 140, 100, 25);
        add(g);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(100, 140, 60, 25);
        female.setBounds(170, 140, 70, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        JLabel d = new JLabel("DOB:");
        d.setBounds(20, 180, 100, 25);
        add(d);

        dob = new JTextField();
        dob.setBounds(100, 180, 150, 25);
        add(dob);

        JLabel a = new JLabel("Address:");
        a.setBounds(20, 220, 100, 25);
        add(a);

        address = new JTextArea();
        address.setBounds(100, 220, 150, 60);
        add(address);

        save = new JButton("Save");
        save.setBounds(100, 300, 80, 30);
        add(save);

        // table
        model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Mobile");
        model.addColumn("Gender");
        model.addColumn("DOB");
        model.addColumn("Address");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300, 60, 400, 300);
        add(sp);

        // button action
        save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveData();
                loadTable();
            }
        });

        loadTable();
    }

    // save to DB
    void saveData() {

        String g = male.isSelected() ? "Male" : "Female";

        try {
            Connection con = connect();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name,mobile,gender,dob,address) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, name.getText());
            ps.setString(2, mobile.getText());
            ps.setString(3, g);
            ps.setString(4, dob.getText());
            ps.setString(5, address.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Saved!");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // load records into table
    void loadTable() {

        model.setRowCount(0);

        try {
            Connection con = connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("name"),
                    rs.getString("mobile"),
                    rs.getString("gender"),
                    rs.getString("dob"),
                    rs.getString("address")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // main method
    public static void main(String[] args) {
        new RegistrationForm().setVisible(true);
    }
}
