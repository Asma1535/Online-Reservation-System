import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LoginFrame extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn;

    LoginFrame() {
        setTitle("Online Reservation Login");
        setSize(400, 300);
        setLayout(null);

        // Background color
        getContentPane().setBackground(new Color(30, 30, 60));

        // Title
        JLabel title = new JLabel("Login System");
        title.setBounds(120, 20, 200, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);
        userLabel.setForeground(Color.WHITE);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 80, 150, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 100, 25);
        passLabel.setForeground(Color.WHITE);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 120, 150, 25);
        add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 170, 100, 35);
        loginBtn.setBackground(new Color(0, 153, 255));
        loginBtn.setForeground(Color.WHITE);
        add(loginBtn);

        loginBtn.addActionListener(this);

        setLocationRelativeTo(null); // ✅ CENTER
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {
            new ReservationFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login!");
        }
    }
}