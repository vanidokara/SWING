import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ToDoApp extends JFrame {
    private DefaultListModel<String> taskModel;
    private JList<String> taskList;
    private JTextField taskField;
    public ToDoApp() {
        setTitle("Java Swing To-Do App");
        setSize(400, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(mainPanel);
        JLabel title = new JLabel("My To-Do List", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 204));
        mainPanel.add(title, BorderLayout.NORTH);
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(taskList);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        taskField = new JTextField();
        taskField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bottomPanel.add(taskField, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton(" Delete Task");
        addButton.setBackground(new Color(0, 153, 76));
        addButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(204, 0, 0));
        deleteButton.setForeground(Color.WHITE);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
            addButton.addActionListener(e -> {
            String task = taskField.getText().trim();
            if (!task.isEmpty()) {
                taskModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please enter a task!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please select a task to delete!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
        taskField.addActionListener(e -> addButton.doClick());
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}