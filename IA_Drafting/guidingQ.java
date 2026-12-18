import javax.swing.*;
import java.awt.Font;
import java.awt.Color;
import java.awt.*;


public class guidingQ extends JFrame{
    public guidingQ(String title){
        if(title.equals("Research Design")){
           setTitle("Research Design: Guiding Questions");
            setBounds(100, 100, 500, 400);
            JPanel qBoard = new JPanel();
            qBoard.setLayout(new BoxLayout(qBoard, BoxLayout.Y_AXIS));
    
            JLabel header = new JLabel("Research Design: Guiding Questions");
            header.setFont(new Font("Arial", Font.BOLD, 18));
            qBoard.add(header);
            header.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(new JLabel(" "));
            qBoard.add(new JLabel(" "));
            
            Font regFont = new Font("Arial", Font.PLAIN, 15);
            JLabel q1 = new JLabel("Do you have your research question or your hypothesis?");
            q1.setFont(regFont);
            q1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q1);
            
            JLabel p1 = new JLabel("—Must have a measurable dependent variable.");
             p1.setFont(regFont);
            p1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p1);
            
            JLabel p2 = new JLabel("—Must have a manipulated independent variable.");
             p2.setFont(regFont);
            p2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p2);
            
            JLabel p3 = new JLabel("—Must have a prediction of what you think will happen.");
             p3.setFont(regFont);
            p3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p3);
            qBoard.add(new JLabel(" "));
            
            JLabel q2 = new JLabel("Have you explained your variables?");
             q2.setFont(regFont);
            q2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q2);
            
            JLabel p4 = new JLabel("—In your doc, you should write your information in a table.");
             p4.setFont(regFont);
            p4.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p4);
            
            JLabel p5 = new JLabel("—Include IV, DV, control variables, and uncontrolled.");
             p5.setFont(regFont);
            p5.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p5);
            qBoard.add(new JLabel(" "));
            
            JLabel q3 = new JLabel("Have you shown your background knowledge?");
             q3.setFont(regFont);
            q3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q3);
            
            JLabel p6 = new JLabel("—Provde conceptual information from online sources or textbook.");
             p6.setFont(regFont);
            p6.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p6);
            qBoard.add(new JLabel(" "));
            
            JLabel q4 = new JLabel("Have you listed your materials, explained your procedure?");
             q4.setFont(regFont);
            q4.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q4);

            JLabel p7 = new JLabel("—In your doc, your materials should be in table format.");
             p7.setFont(regFont);
            p7.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p7);
            qBoard.add(new JLabel(" "));
            
            JLabel q5 = new JLabel("Make sure to consider all safety, ethical, and environmental issues.");
            q5.setFont(regFont);
            q5.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q5);
            
            add(new JScrollPane(qBoard));

            Color LGreen = new Color(155, 207, 160);
            qBoard.setBackground(LGreen);
            
            setVisible(true);
           }
        if(title.equals("Data Analysis")){
           setTitle("Data Analysis: Guiding Questions");
            setBounds(100, 100, 500, 400);
            JPanel qBoard = new JPanel();
            qBoard.setLayout(new BoxLayout(qBoard, BoxLayout.Y_AXIS));
    
            JLabel header = new JLabel("RData Analysis: Guiding Questions");
            header.setFont(new Font("Arial", Font.BOLD, 18));
            qBoard.add(header);
            header.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(new JLabel(" "));
            qBoard.add(new JLabel(" "));
            
            Font regFont = new Font("Arial", Font.PLAIN, 15);
            Font bigFont = new Font("Arial", Font.BOLD, 15);
            JLabel q1 = new JLabel("Do you have your raw data? (qualitative and quantitative)");
            q1.setFont(bigFont);
            q1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q1);
            
            JLabel p1 = new JLabel("—There should be at least one data table for QUANTITATIVE data.");
             p1.setFont(regFont);
            p1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p1);
            
            JLabel p2 = new JLabel("—There should be at least a paragraph for QUALITATIVE data.");
             p2.setFont(regFont);
            p2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p2);
            
            JLabel p3 = new JLabel("—Include measurements and uncertainties.");
             p3.setFont(regFont);
            p3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p3);
            qBoard.add(new JLabel(" "));
            
            JLabel q2 = new JLabel("Do you have processed data?");
             q2.setFont(bigFont);
            q2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q2);
            
            JLabel p4 = new JLabel("—This means using some type of calculation to make graphs.");
             p4.setFont(regFont);
            p4.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p4);
            
            
            JLabel p5 = new JLabel("—Your graphs should have titles, IV, and DV labeled. A line of best fit is also good.");
             p5.setFont(regFont);
            p5.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p5);
            qBoard.add(new JLabel(" "));
            
            JLabel p6 = new JLabel("—Describe your graphs, such as trend patterns.");
             p6.setFont(regFont);
            p6.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p6);
            qBoard.add(new JLabel(" "));
             add(new JScrollPane(qBoard)); 
            Color LGreen = new Color(155, 207, 160);
            qBoard.setBackground(LGreen);
            
            setVisible(true);
           }
        if(title.equals("Conclusion")){
           setTitle("Conclusion: Guiding Questions");
            setBounds(100, 100, 500, 400);
            JPanel qBoard = new JPanel();
            qBoard.setLayout(new BoxLayout(qBoard, BoxLayout.Y_AXIS));
    
            JLabel header = new JLabel("Conclusion: Guiding Questions");
            header.setFont(new Font("Arial", Font.BOLD, 18));
            qBoard.add(header);
            header.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(new JLabel(" "));
            qBoard.add(new JLabel(" "));
            
            Font regFont = new Font("Arial", Font.PLAIN, 15);
            Font bigFont = new Font("Arial", Font.BOLD, 15);
            JLabel q1 = new JLabel("Does your data support or refute your hypothesis? Why and how strongly?");
            q1.setFont(bigFont);
            q1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q1);
            
            JLabel p1 = new JLabel("—Relate back to the science in your background and an article.");
             p1.setFont(regFont);
            p1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p1);
            qBoard.add(new JLabel(" "));
            
            JLabel q2 = new JLabel("What can you conclude related to your research question?");
             q2.setFont(regFont);
            q2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q2);
            qBoard.add(new JLabel(" "));
            
            JLabel q3 = new JLabel("What are key data points or analysis that support your conclusion");
             q3.setFont(regFont);
            q3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q3);

            JLabel p2 = new JLabel("—Trends & Patterns");
             p2.setFont(regFont);
            p2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p2);
            
            
            JLabel p3 = new JLabel("—Do you have a sufficient amount of data?");
             p3.setFont(regFont);
            p3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p3);
            
            JLabel p4 = new JLabel("—Describe any relationships between variables.");
             p4.setFont(regFont);
            p4.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p4);
            
            JLabel p5 = new JLabel("—Any outliers? Standard deviation? Error bars? Explain all statistical tools used.");
             p5.setFont(regFont);
            p5.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p5);
            qBoard.add(new JLabel(" "));
            
             add(new JScrollPane(qBoard)); 
            Color LGreen = new Color(155, 207, 160);
            qBoard.setBackground(LGreen);
            
            setVisible(true);
           }
        if(title.equals("Evaluation")){
           setTitle("Evaluation: Guiding Questions");
            setBounds(100, 100, 500, 400);
            JPanel qBoard = new JPanel();
            qBoard.setLayout(new BoxLayout(qBoard, BoxLayout.Y_AXIS));
    
            JLabel header = new JLabel("Evaluation: Guiding Questions");
            header.setFont(new Font("Arial", Font.BOLD, 18));
            qBoard.add(header);
            header.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(new JLabel(" "));
            qBoard.add(new JLabel(" "));
            
            Font regFont = new Font("Arial", Font.PLAIN, 15);
            Font bigFont = new Font("Arial", Font.BOLD, 15);
            JLabel q1 = new JLabel("What were the weaknesses?");
            q1.setFont(bigFont);
            q1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q1);
            
            JLabel p1 = new JLabel("—Methodology");
             p1.setFont(regFont);
            p1.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p1);
            
            JLabel p2 = new JLabel("—Equipment (could there have been a better tool?)");
             p2.setFont(regFont);
            p2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p2);
            
            JLabel p3 = new JLabel("—Measurement uncertainty");
             p3.setFont(regFont);
            p3.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p3);

            JLabel q2 = new JLabel("What could have been better?");
             q2.setFont(regFont);
            q2.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(q2);
            qBoard.add(new JLabel(" "));
            
            JLabel p4 = new JLabel("—What additional data could have strengthened your conclusion?");
             p4.setFont(regFont);
            p4.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p4);
            
            JLabel p5 = new JLabel("—What improvements could have been made?");
             p5.setFont(regFont);
            p5.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p5);
            
            JLabel p6 = new JLabel("—What are other RQs that could be explored?");
             p6.setFont(regFont);
            p6.setAlignmentX(Component.LEFT_ALIGNMENT);
            qBoard.add(p6);
            qBoard.add(new JLabel(" "));
            
            add(new JScrollPane(qBoard)); 
            Color LGreen = new Color(155, 207, 160);
            qBoard.setBackground(LGreen);
            
            setVisible(true);
           }
        }

    }