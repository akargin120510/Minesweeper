/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minesweeper;

import tiles.TileGrid;
import labels.LabelGrid;
import ui.UI;

/**
 *
 * @author a.kargin
 */
public class Game {
    public static final double EASY = 0.12;
    public static final double NORMAL = 0.15;
    public static final double HARD = 0.20;        
    
    public static final int SMALL = 10;
    public static final int MEDIUM = 20;
    public static final int LARGE = 30; 
    
    TileGrid tileGrid = new TileGrid();
    
    UI ui = new UI();
}
