import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SimpleGui1 implements ActionListener {

    JButton button;

    public static void main(String[] args) {
        SimpleGui1 gui = new SimpleGui1();
        gui.render();
    }

    public void render() {
        JFrame frame = new JFrame("graphical user interface");
        JPanel panel = new JPanel();
        button = new JButton("click");
        button.addActionListener(this);

        button.setBorder( BorderFactory.createLineBorder(Color.BLACK, 1) );
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        panel.add(button);

        frame.add(panel);
        frame.setSize( 300, 200 );
        frame.setVisible(true);
        frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == button) {
            System.out.println("A Button was clicked!");
        }
    }
}