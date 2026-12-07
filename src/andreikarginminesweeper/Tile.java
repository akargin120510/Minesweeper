/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package andreikarginminesweeper;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;
import javax.imageio.ImageIO;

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
                            NINEIMAGEICON;
    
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
        //this.label.addMouseListener(listener);
        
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
    
    private static void newIcons(){
        
    }
}
