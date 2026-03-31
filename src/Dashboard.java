import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame{
    private JButton paymentButton;
    private JButton logoutButton;
    private JPanel Mainpanel2;
    private JButton studentsRecordButton;

    public Dashboard() {
        setContentPane(Mainpanel2);
        setTitle("Login System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300,200);
        setLocationRelativeTo(null);
        setVisible(true);
        paymentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Payment_Form();
                dispose();

            }
        });
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Loginsystem();
                dispose();

            }
        });
        studentsRecordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PaymentData.showrecords();
            }
        });
    }
    public static void main(String[] args) {
        new Dashboard();
    }
}
