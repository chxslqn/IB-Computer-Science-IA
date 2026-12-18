import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.File;
import java.awt.Color;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
public class homePage extends JFrame {
    static ArrayList<Lab> allLabs = new ArrayList<>(); //is this even needed
    public static void loadExistingLabs(){
        File labsFolder = new File("Labs");
        if(!labsFolder.exists()){
            labsFolder.mkdir();
            return;
        }
        File[] labFolders = labsFolder.listFiles(File::isDirectory); //chat
        if(labFolders!=null){
            for(int i = 0; i<labFolders.length;i++){
                File folder = labFolders[i];
                Lab existingLab = new Lab(folder.getName());
                allLabs.add(existingLab);
                System.out.println("Loaded existing lab: " + folder.getName());
        }
        }
    }
   
    public static void main(String[] args) {
        loadExistingLabs();
        JFrame home = new JFrame("Lab Manager: Home Page");
        home.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        home.setSize(400, 200);
        home.setResizable(false);
        home.setLocationRelativeTo(null);
        Color LGreen = new Color(155, 207, 160);
        home.setLayout(new BorderLayout());

     
        JLabel welcome = new JLabel("Welcome to your lab manager!", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 17));
        welcome.setOpaque(true);
        welcome.setBackground(LGreen);
        home.add(welcome, BorderLayout.NORTH);  
     
        
        JPanel findCreate = new JPanel();
        findCreate.setLayout(new FlowLayout());
        findCreate.setBackground(LGreen);
        findCreate.add(new JLabel("Find a lab / Create a lab"));
        

        JTextField inputLab = new JTextField(20);
        findCreate.add(inputLab);

        JButton submit = new JButton("Submit");
        submit.setPreferredSize(new Dimension(100, 30));
        findCreate.add(submit);

        JLabel messageLabel = new JLabel();
        JLabel tester = new JLabel();
        findCreate.add(messageLabel);
        findCreate.add(tester);

        home.add(findCreate, BorderLayout.CENTER);
        home.setVisible(true);

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String titleFinder = inputLab.getText().trim(); //
                
                if (titleFinder.isEmpty()) {
                    tester.setText("Error: Please enter a lab name.");
                    return;
                }

                Lab foundLab = null;
                for (Lab lab : allLabs) {
                    if (lab.getName().equalsIgnoreCase(titleFinder)) {
                        foundLab = lab;
                        break;
                    }
                }

                if (foundLab == null) {
                    Lab newLab = new Lab(titleFinder);
                    allLabs.add(newLab);

                    File newLabFolder = new File("Labs", titleFinder);
                    if (!newLabFolder.exists()) {
                        if (newLabFolder.mkdir()) {
                            System.out.println("Created lab folder: " + newLabFolder.getAbsolutePath());
                            String [] fileNames = {"research_design.txt", "data_analysis.txt", "conclusion.txt", "evaluation.txt"};
                            for(int i = 0; i < fileNames.length; i++){
                                File file = new File(newLabFolder, fileNames[i]);
                                try{
                                    if(file.createNewFile()){
                                        System.out.println("File " + fileNames[i] + " has been created.");
                                    }
                                }catch(IOException x){
                                    System.out.println("Error.");
                                    x.printStackTrace();
                                }
                            }
                        } else {
                            tester.setText("Error: Could not create lab folder for " + titleFinder);
                            return;
                        }
                    }
                    tester.setText("New Lab created: " + titleFinder);
                    openLabWindow(newLab);
                    home.dispose();
                } else {
                    tester.setText("Lab already exists: " + foundLab.getName());
                    openLabWindow(foundLab);
                    home.dispose();
                
                }
            }
        });
        
        home.setVisible(true);
        
    }
    public static void openLabWindow(Lab lab){
        new labEditor(lab);
    }
}