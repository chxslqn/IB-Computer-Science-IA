import javax.swing.*;
import java.awt.event.*;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.Arrays;
import java.io.File;

public class Lab{
    String name;
    File folder;
    
    public Lab(String name){
        this.name = name;
        this.folder = new File("Labs", name);
    }
    
    public File getFolder(){
        return folder;
    }
    
    public String getName(){
        return name;
    }
    
    public void openLab(){
        System.out.println("Opening: " + name + " | Path: " + folder.getAbsolutePath());
        
    }
    
    public void saveLab(){
        System.out.println("Saving...");
    }
    
    public String toString(){
        return "Lab{name = '" + name + ", folder =" + folder.getAbsolutePath() + "}";
    }
}
    