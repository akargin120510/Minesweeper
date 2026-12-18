/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import grid.GameLogic;

/**
 *
 * @author a.kargin
 */
public class Label extends JLabel{              
    
    public Label(int row, int column, ImageIcon icon){        
        super(icon);
                
        addMouseListener(new MouseAdapter() {                   
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    GameLogic.lClick(row, column);
                }else if (SwingUtilities.isRightMouseButton(e)){
                    GameLogic.rClick(row, column);                
                }                                   
            }
        });
    }                     
}
