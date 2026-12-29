import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGUI extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField ageField;

    private JTextArea displayArea;

    private ArrayList<Student> students = new ArrayList<>();

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

    }
}
