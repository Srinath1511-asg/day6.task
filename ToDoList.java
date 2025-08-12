package day6.task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoList extends JFrame {
    private DefaultListModel<String> taskListModel;  // Model to hold tasks
    private JList<String> taskList;                   // List to display tasks
    private JTextField taskInput;                      // Input field for new tasks
    private JButton addButton, deleteButton;           // Buttons for actions

    public ToDoList() {
        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel for input and buttons
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(8,8));

        // Input field
        taskInput = new JTextField();
        panel.add(taskInput, BorderLayout.CENTER);

        // Add Button
        addButton = new JButton("Add Task");
        panel.add(addButton, BorderLayout.EAST);

        // List model and JList to show tasks
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);

        // Scroll pane for the task list
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Delete Button
        deleteButton = new JButton("Delete Selected Task");

        // Layout main frame
        setLayout(new BorderLayout(10, 10));
        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(deleteButton, BorderLayout.SOUTH);

        // Add task on button click
        addButton.addActionListener(e -> {
            String task = taskInput.getText().trim();
            if (!task.isEmpty()) {
                taskListModel.addElement(task);
                taskInput.setText("");            
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a task.");
            }
        });

        // Delete selected task on button click
        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskListModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a task to delete.");
            }
        });
    }

    public static void main(String[] args) {
        // Run the GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new ToDoList().setVisible(true);
        });
    }
}
