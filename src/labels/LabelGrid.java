/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labels;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 *
 * @author a.kargin
 */
public class LabelGrid {
    private static final Image BOMBIMAGE = new ImageIcon("path").getImage();        
    private static final Image EMPTYIMAGE = new ImageIcon("path").getImage();        
    private static final Image ONEIMAGE = new ImageIcon("path").getImage();        
    private static final Image TWOIMAGE = new ImageIcon("path").getImage();        
    private static final Image THREEIMAGE = new ImageIcon("path").getImage();        
    private static final Image FOURIMAGE = new ImageIcon("path").getImage();        
    private static final Image FIVEIMAGE = new ImageIcon("path").getImage();        
    private static final Image SIXIMAGE = new ImageIcon("path").getImage();        
    private static final Image SEVENIMAGE = new ImageIcon("path").getImage();        
    private static final Image EIGHTIMAGE = new ImageIcon("path").getImage();        
    private static final Image NINEIMAGE = new ImageIcon("path").getImage();        
    private static final Image HIDDENIMAGE = new ImageIcon("path").getImage();
    
    private static ImageIcon BOMBIMAGEICON,
                            EMPTYIMAGEICON,
                            ONEIMAGEICON,
                            TWOIMAGEICON,
                            THREEIMAGEICON,
                            FOURIMAGEICON,
                            FIVEIMAGEICON,
                            SIXIMAGEICON,
                            SEVENIMAGEICON,
                            EIGHTIMAGEICON,
                            NINEIMAGEICON,
                            HIDDENIMAGEICON;
    
    private Label[][] labelGrid;
    
    public LabelGrid(){}
    
    public void newGrid(int size){
        labelGrid = new Label[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                
            }
        }
    }
    
    
    
    private static void scaleIcons(int width, int height){
        final int scaleType = Image.SCALE_SMOOTH;       
        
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
