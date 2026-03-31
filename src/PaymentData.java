import javax.swing.*;
import java.util.ArrayList;

public class PaymentData {

    public static ArrayList<String> records = new ArrayList<>();

    public static void showrecords() {

    if(records.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No Records Fund!!");
        return;
        }
    String allrecords = "------ STUDENTS RECORD ------\n" + "\n";

    for( String record: records) {
        allrecords += record + "\n" + "\n";
    }
    JOptionPane.showMessageDialog(null, allrecords);
    }

    public static void main(String[] args) {
        showrecords();
    }
}