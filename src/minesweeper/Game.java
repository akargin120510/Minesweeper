/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minesweeper;

import tiles.Logic;
import labels.LabelGrid;

/**
 *
 * @author a.kargin
 */
public class Game {
    
    public static final double EASY = 0.12;
    public static final double NORMAL = 0.15;
    public static final double HARD = 0.20;   
    public static final double EXTREME = 0.25;
    
    public static final int SMALL = 10;
    public static final int MEDIUM = 20;
    public static final int LARGE = 30; 
    public static final int HUGE = 50; 
    
    private static double difficulty = EASY;
    private static int size = SMALL;      
    
    public static void start(){
        LabelGrid.setup();
        newGame();
    }    
    
    public static void newGame(){
        Logic.newGame(size, difficulty);
        LabelGrid.newGrid(size);
    }        
    
    public static void setDifficulty(double dif){
        difficulty = dif;
        newGame();
    }
    public static void setSize(int s){
        size = s;
        newGame();
    }    
}
