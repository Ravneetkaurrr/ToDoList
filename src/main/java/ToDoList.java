import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ToDoList extends JFrame {
  private JPanel taskPanel;
  private JTextField taskInput;
  private JButton addButton;

  public ToDoList() {
    setTitle("To-Do List");
    setSize(500, 500);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    getContentPane().setBackground(new Color(255, 240, 245)); // pastel pink

    JLabel title = new JLabel("My To-Do List", SwingConstants.CENTER);
    title.setFont(new Font("Comic Sans MS", Font.BOLD, 28));
    title.setForeground(new Color(120, 80, 160));
    add(title, BorderLayout.NORTH);

    taskPanel = new JPanel();
    taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
    taskPanel.setBackground(new Color(255, 250, 255));

    JScrollPane scrollPane = new JScrollPane(taskPanel);
    scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    add(scrollPane, BorderLayout.CENTER);

    JPanel inputPanel = new JPanel(new FlowLayout());
    inputPanel.setBackground(new Color(255, 240, 245));

    taskInput = new JTextField(20);
    taskInput.setFont(new Font("Segoe UI", Font.PLAIN, 18));
    taskInput.setBackground(new Color(255, 245, 238));

    addButton = new JButton("➕ Add Task");
    styleButton(addButton, new Color(186, 220, 236));

    inputPanel.add(taskInput);
    inputPanel.add(addButton);
    add(inputPanel, BorderLayout.SOUTH);

    addButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        String taskText = taskInput.getText().trim();
        if (!taskText.isEmpty()) {
          JCheckBox task = new JCheckBox(taskText);
          task.setFont(new Font("Segoe UI", Font.PLAIN, 18));
          task.setBackground(new Color(255, 250, 255));
          task.setForeground(new Color(70, 50, 100));

          task.addActionListener(ae -> {
            if (task.isSelected()) {
              task.setFont(new Font("Segoe UI", Font.ITALIC, 18));
              task.setForeground(new Color(150, 150, 150));
            } else {
              task.setFont(new Font("Segoe UI", Font.PLAIN, 18));
              task.setForeground(new Color(70, 50, 100));
            }
          });

          taskPanel.add(task);
          taskPanel.revalidate();
          taskPanel.repaint();
          taskInput.setText("");
        } else {
          JOptionPane.showMessageDialog(null, "Please enter a task!");
        }
      }
    });
  }

  private void styleButton(JButton button, Color bgColor) {
    button.setBackground(bgColor);
    button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

    button.addMouseListener(new java.awt.event.MouseAdapter() {
      public void mouseEntered(java.awt.event.MouseEvent evt) {
        button.setBackground(bgColor.darker());
      }

      public void mouseExited(java.awt.event.MouseEvent evt) {
        button.setBackground(bgColor);
      }
    });
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new ToDoList().setVisible(true));
  }
}
