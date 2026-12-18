/** Required package class namespace */
package minesweeper;

import grid.Logic;
import ui.UIManager;

/*
 * Main - MineSweeper
 * 
 * @author Andrei
 * @since Dec 1, 2026
*/
public class Main
{    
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
    
    /**
     * Main method for the project
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {        
        UIManager.loadImages();
        newGame();
    }
    
    public static void newGame(){
        Logic.newGame(size, difficulty);
        UIManager.newGrid(size);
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

