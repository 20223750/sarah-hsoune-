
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
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Student information form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        formPanel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        add(formPanel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Student");
        JButton viewButton = new JButton("View Students");

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.SOUTH);

        // Add student button
        addButton.addActionListener(e -> addStudent());

        // View students button
        viewButton.addActionListener(e -> viewStudents());
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String email = emailField.getText();
            int age = Integer.parseInt(ageField.getText());

            Student student = new Student(id, name, email, age);
            students.add(student);

            JOptionPane.showMessageDialog(this, "Student added successfully!");

            idField.setText("");
            nameField.setText("");
            emailField.setText("");
            ageField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID and age.");
        }
    }

    private void viewStudents() {
        displayArea.setText("");

        if (students.isEmpty()) {
            displayArea.setText("No students added yet.");
            return;
        }

        for (Student student : students) {
            displayArea.append(
                "Student ID: " + student.getStudentId() + "\n" +
                "Name: " + student.getName() + "\n" +
                "Email: " + student.getEmail() + "\n" +
                "Age: " + student.getAge() + "\n" +
                "--------------------------\n"
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGUI gui = new StudentGUI();
            gui.setVisible(true);
        });
    }
}
