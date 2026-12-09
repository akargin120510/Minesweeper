/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labels;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import tiles.TileGrid;

/**
 *
 * @author a.kargin
 */
public class Label {    
    private int row = 0;
    private int column = 0;
    private JLabel label = new JLabel();       
    
    public Label(int row, int column, ImageIcon icon){
        MouseListener listener = new MouseListener() {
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
                    TileGrid.lClick(row, column);
                }else if (SwingUtilities.isRightMouseButton(e)){
                    TileGrid.rClick(row, column);                
                }                                   
            }
        };
        
        this.label = new JLabel(icon);        
        this.row = row;
        this.column = column;
        this.label.addMouseListener(listener);
    }         
    
    public void setIcon(ImageIcon icon){
        this.label.setIcon(icon);
    }
    
    public JLabel label(){
        return this.label;
    }        
}
