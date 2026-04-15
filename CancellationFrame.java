import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CancellationFrame extends JFrame implements ActionListener {

    JTextField pnr;
    JButton cancelBtn;

    CancellationFrame() {
        setTitle("Cancellation Form");
        setSize(300, 220);
        setLayout(null);

        // 🎨 Background Color
        getContentPane().setBackground(new Color(60, 20, 20));

        JLabel title = new JLabel("Cancel Ticket");
        title.setBounds(80, 10, 150, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title);

        JLabel l1 = new JLabel("Enter PNR:");
        l1.setBounds(30, 60, 100, 25);
        l1.setForeground(Color.WHITE);
        add(l1);

        pnr = new JTextField();
        pnr.setBounds(120, 60, 120, 25);
        add(pnr);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(90, 120, 100, 35);
        cancelBtn.setBackground(new Color(255, 0, 0));
        cancelBtn.setForeground(Color.WHITE);
        add(cancelBtn);

        cancelBtn.addActionListener(this);

        // 🎯 Center Window
        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        new SuccessFrame("❌ Ticket Cancelled Successfully!", new Color(150, 0, 0));
    }
}