import javax.swing.JFrame;
import javax.swing.JLabel;

public class App {
    public static void main(String[] args) throws Exception {
        

        JFrame frame = new JFrame("AR Logger V1.0");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("My Accomplishment today");
        title.setBounds(10, 10, 0, 0);
        frame.add(title);

        frame.setSize(500, 500);

        frame.setVisible(true);
    }
}
