import java.awt.*;
import javax.swing.*;

public class mainFrame extends JFrame{
    public void initialize(){
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(128,128,255));

        setTitle("Welcome");
        setSize(700,500);
        setMininumSize(new Dimension(400,500));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
    }
}