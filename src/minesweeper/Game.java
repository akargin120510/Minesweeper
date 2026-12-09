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
    public static final double EXTREME = 0.5;
    
    public static final int SMALL = 10;
    public static final int MEDIUM = 20;
    public static final int LARGE = 30; 
    public static final int HUGE = 50; 
    
    private static double difficulty = EASY;
    private static int size = SMALL;      
    
    private static UI ui = new UI();
    
    public static void start(){
        TileGrid.newGrid(size, difficulty);        
        System.out.println("ww");
        LabelGrid.setUI(ui);
        
        System.out.println("about to add labels");
        LabelGrid.newGrid(size);
    }    
}
