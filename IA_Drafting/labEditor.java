import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileWriter;

public class labEditor extends JFrame{
        public Lab lab;
        public JFrame editor;
        public JTextArea rDText;
        public JTextArea dAText;
        public JTextArea conText;
        public JTextArea evalText;
        public static void main(String[]args){
            Lab myLab = new Lab("Exp. 1");
            new labEditor(myLab);
        }
        
        public labEditor(Lab lab){
            this.lab = lab; 
            rDText = new JTextArea();
            dAText = new JTextArea();
            conText = new JTextArea();
            evalText = new JTextArea();
            
            setup(rDText);
            setup(dAText);
            setup(conText);
            setup(evalText);
            
            load(); 
            
            editor = new JFrame("Lab editor: " + lab);
            editor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            editor.setSize(600, 400);
        
            showMainMenu();
            editor.setVisible(true);
        }
        
        public void setup(JTextArea textArea){
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
        }
        
        public void load(){ 
            File labFolder = new File("Labs", lab.getName());
            if(!labFolder.exists()){
                return;
            }
            loadFromFile(new File(labFolder, "research_design.txt"), rDText);
            loadFromFile(new File(labFolder, "data_analysis.txt"), dAText);
            loadFromFile(new File(labFolder, "conclusion.txt"), conText);
            loadFromFile(new File(labFolder, "evaluation.txt"), evalText);
        }
        
        public void loadFromFile(File file, JTextArea textArea){ 
            if(file.exists()){
                try{
                    Scanner x = new Scanner(file);
                    x.useDelimiter("\\Z");
                    if(x.hasNext()){
                        textArea.setText(x.next());
                    }
                    x.close();
                }catch(IOException e){
                    e.printStackTrace();
                }
            }
        }
        
        public void save(){ 
            File labFolder = new File ("Labs", lab.getName());
            if(!labFolder.exists()){
                labFolder.mkdirs();
            }
            saveToFile(new File(labFolder, "research_design.txt"), rDText);
            saveToFile(new File(labFolder, "data_analysis.txt"), dAText);
            saveToFile(new File(labFolder, "conclusion.txt"), conText);
            saveToFile(new File(labFolder, "evaluation.txt"), evalText);
        }
        
         public void saveToFile(File file, JTextArea textArea){ 
            try(FileWriter writer = new FileWriter(file)){
                writer.write(textArea.getText());
                System.out.println("Saved content to: " + file.getName());
            }catch(IOException e){
                System.err.println("Error saving file: " + file.getName());
                e.printStackTrace();
            }
        }
        
        public void showMainMenu(){
            save();
            editor.getContentPane().removeAll();
            editor.setLayout(new GridLayout(3, 2, 10, 5));
            Color LGreen = new Color(155, 207, 160);
            editor.getContentPane().setBackground(LGreen); 
            
            JButton resDes = new JButton("Research Design");
            resDes.addActionListener(new ActionListener(){ 
            public void actionPerformed(ActionEvent e){
                showTextField("Research Design", rDText);
            }
            });
            editor.add(resDes);
            
            JButton datAna = new JButton("Data Analysis");
            datAna.addActionListener(new ActionListener(){ 
            public void actionPerformed(ActionEvent e){
                showTextField("Data Analysis", dAText);
            }
            });
            editor.add(datAna);
            
            JButton conc = new JButton("Conclusion");
            conc.addActionListener(new ActionListener(){ 
            public void actionPerformed(ActionEvent e){
                showTextField("Conclusion", conText);
            }
            });
            editor.add(conc);
            
            JButton eval = new JButton("Evaluation");
            eval.addActionListener(new ActionListener(){ 
            public void actionPerformed(ActionEvent e){
                showTextField("Evaluation", evalText);
            }
            });
            editor.add(eval);
            
            JButton back = new JButton("Back to home");
            back.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                   editor.dispose();
                   new homePage();
                }
            });
            editor.add(back);
            
            
            editor.revalidate();
            editor.repaint();
        }
        public void showTextField(String title, JTextArea textArea){
            editor.getContentPane().removeAll();
            editor.setLayout(new BorderLayout());
            Color LGreen = new Color(155, 207, 160);
            editor.getContentPane().setBackground(LGreen);
            
            JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
            //fonts
            editor.add(titleLabel, BorderLayout.NORTH);
            
            JScrollPane textScroll = new JScrollPane(textArea);
            editor.add(textScroll, BorderLayout.CENTER);

            JPanel buttons = new JPanel(new GridLayout(1, 2, 10,0));
            
            JButton back = new JButton("Back to Menu");
            back.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                showMainMenu();
            }
            });
            buttons.add(back);
            
            JButton checklist = new JButton("Checklist");
            checklist.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    new guidingQ(title);       
                }
            }); 
            buttons.add(checklist);
                        
            editor.add(buttons, BorderLayout.SOUTH);
            editor.add(textScroll, BorderLayout.CENTER);
            
            editor.revalidate();
            editor.repaint();
            editor.setVisible(true);
        }
    }   