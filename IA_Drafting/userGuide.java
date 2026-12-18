import javax.swing.*;
import java.awt.Font;

public class userGuide extends JFrame{
        public userGuide(){
            setTitle("User Guide");
            setSize(500, 400);
            JPanel guide = new JPanel();
            guide.setLayout(new BoxLayout(guide, BoxLayout.Y_AXIS));
            
            JLabel header = new JLabel("User Guide");
            Font headerFont = new Font("Arial", Font.BOLD, 18);
            Font regFont = new Font("Arial", Font.PLAIN, 15);
            header.setFont(headerFont);
            panel.add(header);
            qBoard.add(new JLabel(" "));
            qBoard.add(new JLabel(" "));
            
            //qBoard.add(makeLabel("Use the buttons on the home scree
        }
    }
