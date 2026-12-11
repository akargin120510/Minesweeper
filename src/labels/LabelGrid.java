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
            
    public static final int EMPTY = 0;
    public static final int ONE = 1;
    public static final int TWO = 2;
    public static final int THREE = 3;
    public static final int FOUR = 4;
    public static final int FIVE = 5;
    public static final int SIX = 6;
    public static final int SEVEN = 7;
    public static final int EIGHT = 8;   
    public static final int FLAG = 9;
    public static final int BADFLAG = 10;
    public static final int BOMB = 11;
    public static final int BOMBPRESSED = 12;
    public static final int HIDDEN = 13;
    
    private static final String[] paths = { "/images/EMPTY.png",
                                            "/images/ONE.png",                                            
                                            "/images/TWO.png",
                                            "/images/THREE.png",
                                            "/images/FOUR.png",
                                            "/images/FIVE.png",
                                            "/images/SIX.png",
                                            "/images/SEVEN.png",
                                            "/images/EIGHT.png",
                                            "/images/FLAG.png",
                                            "/images/BADFLAG.png",
                                            "/images/BOMB.png",
                                            "/images/BOMBPRESSED.png",
                                            "/images/HIDDEN.png",};
    
    private static final Image[] images = new Image[14];              
    private static ImageIcon[] icons = new ImageIcon[14];
    private static Label[][] labelGrid;            
    private static UI userI = new UI();      
    
    public static void setup(){                
        for (int i = 0; i < images.length; i++) {
            images[i] = new ImageIcon(LabelGrid.class.getResource(paths[i])).getImage();
        }
    }
    
    public static void newGrid(int size){
        int labelHeight = userI.gridHeight()/size;
        int labelWidth = userI.gridWidth()/size;
        
        scaleIcons(labelHeight, labelWidth);
        
        labelGrid = new Label[size][size];   
        
        userI.reset();
        
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                labelGrid[row][column] = new Label(row,column,icons[HIDDEN]);                 
                userI.addLabel(labelGrid[row][column].label());
            }
        }     
        
        addLabels(size);    
        userI.refresh();
    }
    
    public static void setIcon(int row, int column, int index){
        ImageIcon icon;
        
        icon = icons[index];
        
        labelGrid[row][column].setIcon(icon);        
    }
    
    public static void addLabels(int size){
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                userI.addLabel(labelGrid[row][column].label());
            }
        }        
    }        
    
    private static void scaleIcons(int heigth, int width){
        final int scaleType = Image.SCALE_SMOOTH;       
                
        for (int i = 0; i < icons.length; i++) {
            icons[i] = new ImageIcon(images[i].getScaledInstance(width,heigth, scaleType));
        }       
    }
}
