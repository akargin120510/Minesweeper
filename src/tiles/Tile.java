/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiles;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;
import java.awt.Image;

/**
 *
 * @author a.kargin
 */
public class Tile {
    //states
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
    
    private int row = 0;
    private int column = 0;
    private int state = EMPTY;
    private boolean visible;
    private boolean flagged;
    private JLabel label = new JLabel();
    
    private MouseListener listener = new MouseListener() {
        @Override
        public void mouseExited(MouseEvent e){}
        @Override
        public void mouseEntered(MouseEvent e){}
        @Override
        public void mouseReleased(MouseEvent e){}
        @Override
        public void mouseClicked(MouseEvent e){}        
        @Override
        public void mousePressed(MouseEvent e) {
            if (SwingUtilities.isLeftMouseButton(e)) {
                TileGrid.clicked(row, column);
            }else if (SwingUtilities.isRightMouseButton(e)){
                TileGrid.flagged(row, column);                
            }                                   
        }                
    };            
    
    public Tile(int row, int column, int state){
        this.row = row;
        this.column = column;
        this.state = state;
        this.visible = false;
        this.flagged = false;
        this.label = new JLabel(HIDDENIMAGEICON);
        this.label.addMouseListener(listener);
        
        
        
    }
    
    public JLabel label(){
        return label;
    }
            
    public boolean isVisible(){        
        return this.visible;
    }   
           
    
    public boolean isEmpty(){
        return this.state == EMPTY;
    }
    
    public boolean isBomb(){
        return this.state == BOMB;
    }
    
    public int getState(){
        return this.state;
    }
    
    public void toggleFlag(){
        if (flagged) {
            this.label.setIcon(null);            
        }else{
            this.label.setIcon(null);            
        }
        
        flagged = !flagged;
    }
    
    public void reveal(){
        this.visible = true;
        
        switch (state){
            case BOMB ->{}
            case EMPTY ->{}
            case ONE ->{}
            case TWO ->{}
            case THREE ->{}
            case FOUR ->{}
            case FIVE ->{}
            case SIX ->{}
            case SEVEN ->{}
            case EIGHT ->{}
        }
    }     
    
    private static void newIcons(int width, int height){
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
