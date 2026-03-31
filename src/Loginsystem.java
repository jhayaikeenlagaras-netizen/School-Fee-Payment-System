import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Loginsystem extends JFrame{
    private JTextField userT;
    private JTextField passwordT;
    private JButton loginButton;
    private JPanel Mainpanel1;

    public Loginsystem() {
        setContentPane(Mainpanel1);
        setTitle("Login System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300,200);
        setLocationRelativeTo(null);
        setVisible(true);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = userT.getText();
                String pass = new
                        String(passwordT.getText());
                if (user.equalsIgnoreCase("admin") && pass.equals("12345678")) {
                    new Dashboard();
                        dispose();
                } else  {
                    JOptionPane.showMessageDialog(null,"Invalid Login");
                }
            }
        });
    }
public static void main(String[] args) {
    new Loginsystem();
    }
}