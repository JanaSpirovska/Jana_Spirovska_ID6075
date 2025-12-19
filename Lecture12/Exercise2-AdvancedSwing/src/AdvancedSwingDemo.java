import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdvancedSwingDemo extends JFrame implements ActionListener {
    private JCheckBox checkBox1, checkBox2, checkBox3;
    private JRadioButton radio1, radio2, radio3;
    private JComboBox<String> comboBox;
    private JList<String> list;
    private JSlider slider;
    private JProgressBar progressBar;
    private JButton startButton, resetButton;

    public AdvancedSwingDemo() {
        setTitle("Advanced Java GUI");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        JPanel selectionPanel = createSelectionPanel();
        tabbedPane.addTab("Selection components", selectionPanel);

        JPanel valuePanel = createValuePanel();
        tabbedPane.addTab("Value components", valuePanel);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        startButton = new JButton("Start");
        resetButton = new JButton("Reset");
        startButton.addActionListener(this);
        resetButton.addActionListener(this);
        buttonPanel.add(startButton);
        buttonPanel.add(resetButton);

        add(tabbedPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JPanel createSelectionPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 15));

        JPanel checkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        checkPanel.add(new JLabel("Checkboxes"));
        checkBox1 = new JCheckBox("Option 1");
        checkBox2 = new JCheckBox("Option 2");
        checkBox3 = new JCheckBox("Option 3");
        checkPanel.add(checkBox1);
        checkPanel.add(checkBox2);
        checkPanel.add(checkBox3);
        panel.add(checkPanel);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.add(new JLabel("Radio options: "));
        radio1 = new JRadioButton("Choice A");
        radio2 = new JRadioButton("Choice B");
        radio3 = new JRadioButton("Choice C");
        radioPanel.add(radio1);
        radioPanel.add(radio2);
        radioPanel.add(radio3);
        panel.add(radioPanel);

        JPanel comboPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] options = {"Item 1", "Item 2", "Item 3"};
        comboBox = new JComboBox<>(options);
        comboPanel.add(comboBox);
        panel.add(comboPanel);

        JPanel listPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] values = {"Apple", "Orange", "Kiwi"};
        list = new JList<>(values);
        listPanel.add(list);
        panel.add(listPanel);

        return panel;
    }

    public JPanel createValuePanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 15));

        JPanel sliderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        slider = new JSlider(0, 100, 0);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setMajorTickSpacing(20);
        slider.setMinorTickSpacing(5);
        sliderPanel.add(slider);
        panel.add(sliderPanel);

        JPanel progressPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressPanel.add(progressBar);
        panel.add(progressPanel);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButton) {
            Timer timer = new Timer(100, new ActionListener() {
                int progress = 0;

                @Override
                public void actionPerformed(ActionEvent e) {
                    progress += 5;
                    progressBar.setValue(progress);
                    if (progress >= 100) {
                        ((Timer) e.getSource()).stop();
                        JOptionPane.showMessageDialog(AdvancedSwingDemo.this, "This works.");
                    }
                }
            });
            timer.start();
        } else if (e.getSource() == resetButton) {
            checkBox1.setSelected(false);
            checkBox2.setSelected(false);
            checkBox3.setSelected(false);
            radio1.setSelected(false);
            radio2.setSelected(false);
            radio3.setSelected(false);
            comboBox.setSelectedIndex(0);
            list.clearSelection();
            progressBar.setValue(0);
        }
    }
}
