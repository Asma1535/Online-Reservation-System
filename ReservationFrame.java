import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ReservationFrame extends JFrame implements ActionListener {

    JTextField name, trainNo, from, to, date;
    JComboBox<String> classType;
    JButton reserveBtn, cancelBtn;

    ReservationFrame() {
        setTitle("Reservation System");
        setSize(600, 500);

        // ✅ Center layout
        setLayout(new GridBagLayout());

        // ✅ Create panel (this will be centered)
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(400, 380));
        panel.setBackground(new Color(20, 40, 60));

        // Title
        JLabel title = new JLabel("Reservation Form");
        title.setBounds(120, 10, 200, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(30, 50, 100, 25);
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        name = new JTextField();
        name.setBounds(150, 50, 150, 25);
        panel.add(name);

        JLabel l2 = new JLabel("Train No:");
        l2.setBounds(30, 90, 100, 25);
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        trainNo = new JTextField();
        trainNo.setBounds(150, 90, 150, 25);
        panel.add(trainNo);

        JLabel l3 = new JLabel("From:");
        l3.setBounds(30, 130, 100, 25);
        l3.setForeground(Color.WHITE);
        panel.add(l3);

        from = new JTextField();
        from.setBounds(150, 130, 150, 25);
        panel.add(from);

        JLabel l4 = new JLabel("To:");
        l4.setBounds(30, 170, 100, 25);
        l4.setForeground(Color.WHITE);
        panel.add(l4);

        to = new JTextField();
        to.setBounds(150, 170, 150, 25);
        panel.add(to);

        JLabel l5 = new JLabel("Date:");
        l5.setBounds(30, 210, 100, 25);
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        date = new JTextField();
        date.setBounds(150, 210, 150, 25);
        panel.add(date);

        JLabel l6 = new JLabel("Class:");
        l6.setBounds(30, 250, 100, 25);
        l6.setForeground(Color.WHITE);
        panel.add(l6);

        String classes[] = { "Sleeper", "AC", "General" };
        classType = new JComboBox<>(classes);
        classType.setBounds(150, 250, 150, 25);
        panel.add(classType);

        // Buttons
        reserveBtn = new JButton("Reserve");
        reserveBtn.setBounds(50, 310, 120, 35);
        reserveBtn.setBackground(new Color(0, 200, 100));
        reserveBtn.setForeground(Color.WHITE);
        panel.add(reserveBtn);

        cancelBtn = new JButton("Cancel Ticket");
        cancelBtn.setBounds(200, 310, 140, 35);
        cancelBtn.setBackground(new Color(255, 80, 80));
        cancelBtn.setForeground(Color.WHITE);
        panel.add(cancelBtn);

        reserveBtn.addActionListener(this);
        cancelBtn.addActionListener(this);

        // ✅ Add panel to frame (CENTER)
        add(panel);

        // Center window on screen
        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == reserveBtn) {
            new SuccessFrame("✅ Reservation Successful!", new Color(0, 150, 0));
        }

        if (e.getSource() == cancelBtn) {
            new CancellationFrame();
        }
    }
}