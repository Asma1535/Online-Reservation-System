import javax.swing.*;
import java.awt.*;

class SuccessFrame extends JFrame {

    SuccessFrame(String message, Color bgColor) {

        setTitle("Status");

        // Full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // Background color
        getContentPane().setBackground(bgColor);

        // Big message label
        JLabel label = new JLabel(message, JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 50));
        label.setForeground(Color.WHITE);

        add(label, BorderLayout.CENTER);

        setVisible(true);
    }
}