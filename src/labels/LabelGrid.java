/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labels;

import java.awt.Image;
import javax.swing.ImageIcon;
import ui.UI;

/**
 *
 * @author a.kargin
 */
public class LabelGrid {        
    
    public static final int FLAG = -5;
    public static final int BADFLAG = -4;
    public static final int BOMBPRESSED = -3;
    public static final int HIDDEN = -2;
    public static final int BOMB = -1;
    public static final int EMPTY = 0;
    public static final int ONE = 1;
    public static final int TWO = 2;
    public static final int THREE = 3;
    public static final int FOUR = 4;
    public static final int FIVE = 5;
    public static final int SIX = 6;
    public static final int SEVEN = 7;
    public static final int EIGHT = 8;        
    
    private static final Image FLAGIMAGE = new ImageIcon("/src/images/FLAG.png").getImage();    
    private static final Image BADFLAGIMAGE = new ImageIcon("path").getImage();
    private static final Image BOMBIMAGE = new ImageIcon("path").getImage();  
    private static final Image BOMBPRESSEDIMAGE = new ImageIcon("path").getImage();         
    private static final Image HIDDENIMAGE = new ImageIcon("path").getImage();
    private static final Image EMPTYIMAGE = new ImageIcon("path").getImage();        
    private static final Image ONEIMAGE = new ImageIcon("path").getImage();        
    private static final Image TWOIMAGE = new ImageIcon("path").getImage();        
    private static final Image THREEIMAGE = new ImageIcon("path").getImage();        
    private static final Image FOURIMAGE = new ImageIcon("path").getImage();        
    private static final Image FIVEIMAGE = new ImageIcon("path").getImage();        
    private static final Image SIXIMAGE = new ImageIcon("path").getImage();        
    private static final Image SEVENIMAGE = new ImageIcon("path").getImage();        
    private static final Image EIGHTIMAGE = new ImageIcon("path").getImage();               
   
    private static ImageIcon FLAGIMAGEICON,
                            BADFLAGIMAGEICON,
                            BOMBIMAGEICON,
                            BOMBPRESSEDIMAGEICON,
                            HIDDENIMAGEICON,                            
                            EMPTYIMAGEICON,
                            ONEIMAGEICON,
                            TWOIMAGEICON,
                            THREEIMAGEICON,
                            FOURIMAGEICON,
                            FIVEIMAGEICON,
                            SIXIMAGEICON,
                            SEVENIMAGEICON,
                            EIGHTIMAGEICON,
                            NINEIMAGEICON;
    
    private static UI userI;
    
    private static Label[][] labelGrid;
    
    public LabelGrid(){
    }
    
    public static void setUI(UI ui){
        userI = ui;
    }
    
    public static void newGrid(int size){
        scaleIcons(size, size);
        
        labelGrid = new Label[size][size];
        
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                labelGrid[row][column] = new Label(row,column,HIDDENIMAGEICON);                  
                userI.addLabel(labelGrid[row][column].label());
            }
        }     
        
        addLabels(size);
    }
    
    public static void setIcon(int row, int column, int state){
        ImageIcon icon;
        
        switch (state){            
            case FLAG ->{icon = FLAGIMAGEICON;}
            case BADFLAG ->{icon = BADFLAGIMAGEICON;}
            case BOMBPRESSED ->{icon = BOMBPRESSEDIMAGEICON;}
            case HIDDEN->{icon = HIDDENIMAGEICON;}
            case BOMB->{icon = BOMBIMAGEICON;}
            case EMPTY->{icon = EMPTYIMAGEICON;}
            case ONE->{icon = ONEIMAGEICON;}
            case TWO->{icon = TWOIMAGEICON;}
            case THREE->{icon = THREEIMAGEICON;}
            case FOUR->{icon = FOURIMAGEICON;}
            case FIVE->{icon = FIVEIMAGEICON;}
            case SIX->{icon = SIXIMAGEICON;}
            case SEVEN->{icon = SEVENIMAGEICON;}
            default ->{icon = EIGHTIMAGEICON;}
        }
        
        labelGrid[row][column].setIcon(icon);        
    }
    
    public static void addLabels(int size){
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                userI.addLabel(labelGrid[row][column].label());
            }
        }
        System.out.println("adding labels");
        userI.revalidate();
        userI.repaint();
    }
    
    private static void scaleIcons(int width, int height){
        final int scaleType = Image.SCALE_SMOOTH;       
                
        FLAGIMAGEICON = new ImageIcon(BOMBPRESSEDIMAGE.getScaledInstance(width, height, scaleType));
        BADFLAGIMAGEICON = new ImageIcon(BOMBPRESSEDIMAGE.getScaledInstance(width, height, scaleType));
        BOMBPRESSEDIMAGEICON = new ImageIcon(BOMBPRESSEDIMAGE.getScaledInstance(width, height, scaleType));
        BOMBIMAGEICON = new ImageIcon(BOMBIMAGE.getScaledInstance(width, height, scaleType));
        EMPTYIMAGEICON = new ImageIcon(EMPTYIMAGE.getScaledInstance(width, height, scaleType));
        ONEIMAGEICON = new ImageIcon(ONEIMAGE.getScaledInstance(width, height, scaleType));
        TWOIMAGEICON = new ImageIcon(TWOIMAGE.getScaledInstance(width, height, scaleType));
        THREEIMAGEICON = new ImageIcon(THREEIMAGE.getScaledInstance(width, height, scaleType));
        FOURIMAGEICON = new ImageIcon(FOURIMAGE.getScaledInstance(width, height, scaleType));
        FIVEIMAGEICON = new ImageIcon(FIVEIMAGE.getScaledInstance(width, height, scaleType));
        SIXIMAGEICON = new ImageIcon(SIXIMAGE.getScaledInstance(width, height, scaleType));
        SEVENIMAGEICON = new ImageIcon(SEVENIMAGE.getScaledInstance(width, height, scaleType));
        EIGHTIMAGEICON = new ImageIcon(EIGHTIMAGE.getScaledInstance(width, height, scaleType));
        HIDDENIMAGEICON = new ImageIcon(HIDDENIMAGE.getScaledInstance(width, height, scaleType));
    }
}
