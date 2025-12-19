import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingDemo extends JFrame implements ActionListener {
    private JLabel nameLabel;
    private JTextField textField;
    private JTextArea textArea;
    private JButton startButton, resetButton, exitButton;
    private JTextField ageField;
    private JLabel statusLabel;

    public SwingDemo() {
        setTitle("Simple Java GUI Swing app");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        nameLabel = new JLabel("Enter your name: ");
        textField = new JTextField(30);
        textArea = new JTextArea(10, 40);
        ageField = new JTextField(5);

        startButton = new JButton("Start Demo");
        resetButton = new JButton("Reset");
        exitButton = new JButton("Exit");

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(nameLabel);
        topPanel.add(textField);
        topPanel.add(new JLabel("Age: "));
        topPanel.add(ageField);
        add(topPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());  // Fixed spelling here
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(startButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(exitButton);

        startButton.addActionListener(this);
        resetButton.addActionListener(this);
        exitButton.addActionListener(this);

        bottomPanel.add(buttonPanel);
        statusLabel = new JLabel("Ready");
        bottomPanel.add(statusLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButton) {
            String name = textField.getText().trim();
            String ageText = ageField.getText().trim();  // Fix to use ageField

            if (name.length() < 2) {
                textArea.setText("Error: Name should contain more than two characters.");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageText);
                if (age < 2 || age > 120) {
                    throw new NumberFormatException();
                }
                if (!name.trim().isEmpty()) {
                    textArea.setText("");  // Clear previous output before appending new text
                    textArea.append("Hello " + name + "\n");
                    textArea.append("This is a simple Java GUI application.\n");
                    textArea.append("You are " + age + " years old.\n");
                    statusLabel.setText("Validation passed");
                }
            } catch (NumberFormatException exception) {
                textArea.setText("Age should be a number between 1 and 120");
                statusLabel.setText("Invalid input");
            }
        } else if (e.getSource() == resetButton) {
            textField.setText(""); // Resets the name field
            ageField.setText("");  // Resets the age field
            textArea.setText("");  // Resets the text area
            statusLabel.setText("Data cleared");
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new SwingDemo();
    }
}
