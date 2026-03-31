import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Payment_Form extends JFrame {
    private JTextField nameT;
    private JTextField totalfeeT;
    private JTextField amountpaidT;
    private JLabel balance;
    private JButton computeBalanceButton;
    private JButton generateRecieptButton;
    private JPanel Mainpanel3;
    private JButton exitButton;
    private JTextField programT;
    private JTextField dateT;

    public Payment_Form() {
        setContentPane(Mainpanel3);
        setTitle("Login System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500,300);
        setLocationRelativeTo(null);
        setVisible(true);
        computeBalanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (totalfeeT.getText().isEmpty() || amountpaidT.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill up all required fields!");
                    return;
                }

                try {
                    double fee = Double.parseDouble(totalfeeT.getText());
                    double paid = Double.parseDouble(amountpaidT.getText());
                    balance.setText(String.valueOf(fee-paid));
                }catch (NumberFormatException ee) {
                    JOptionPane.showMessageDialog(null, "Invalid Input");
                }
            }
        });
        generateRecieptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (nameT.getText().isEmpty() || programT.getText().isEmpty() ||
                        dateT.getText().isEmpty() || totalfeeT.getText().isEmpty() ||
                        amountpaidT.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null, "Please complete all fields!");
                    return;
                }

                String receipt= "------- RECEIPT -------\n" + "Student name: " + nameT.getText() + "\nProgram: " + programT.getText()
                + "\nDate: " + dateT.getText() + "\nTotal Fee: " + totalfeeT.getText()
                        + "\nAmount Paid: " + amountpaidT.getText() + "\nBalance: " + balance.getText() + "\n----------------------------";

                PaymentData.records.add(receipt);

                JOptionPane.showMessageDialog(null,receipt);

                new Dashboard();
                dispose();
            }
        });
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Dashboard();
                dispose();
            }
        });
    }
    public static void main(String[] args) {
        new Payment_Form();
    }
}
