


import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * Value_calculation
 */
public class value_calculation{

    JButton b1, b2;
    JFrame frame;
    JLabel l1, l2, l3;
    JTextField t1, t2, t3;

    value_calculation() {

        frame = new JFrame("Calculation");
        frame.setSize(300, 300);
        frame.setLayout(null);

        l1 = new JLabel("First Number");
        l1.setBounds(30, 10, 100, 20);
        frame.add(l1);

        t1 = new JTextField("");
        t1.setBounds(30, 30, 100, 20);
        frame.add(t1);

        l2 = new JLabel("Second Number");
        l2.setBounds(30, 50, 100, 20);
        frame.add(l2);

        t2 = new JTextField("");
        t2.setBounds(30, 70, 100, 20);
        frame.add(t2);

        b1 = new JButton("Addition");
        b1.setBounds(30, 100, 100, 30);
        frame.add(b1);

        b2 = new JButton("Subtraction");
        b2.setBounds(140, 100, 100, 30);
        frame.add(b2);

        l3 = new JLabel("Result");
        l3.setBounds(30, 130, 100, 20);
        frame.add(l3);

        t3 = new JTextField("");
        t3.setBounds(70, 130, 100, 20);
        frame.add(t3);

        // Addition Button
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());

                int sum = a + b;

                t3.setText(String.valueOf(sum));
            }
        });

        // Subtraction Button
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());

                int sub = a - b;

                t3.setText(String.valueOf(sub));
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new value_calculation();
    }
}
