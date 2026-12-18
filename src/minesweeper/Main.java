//package
package minesweeper;

//imports for game logic and manager classes for sound and user interface
import grid.GameLogic;
import ui.UIManager;
import audio.SoundManager;

/*
 * Main - Main class for MineSweeper game
 * 
 * @author Andrei
 * @since Dec 1, 2026
*/
public class Main
{    
    //constants for difficulties -> the amount of bomb tiles for every safe tile
    public static final double EASY = 0.12;
    public static final double NORMAL = 0.15;
    public static final double HARD = 0.20;   
    public static final double EXTREME = 0.25;
    
    //constants for grid sizes -> the tile amount in a side of a square grid
    public static final int SMALL = 10;
    public static final int MEDIUM = 20;
    public static final int LARGE = 30; 
    public static final int HUGE = 50; 
    
    //private variables for current selected difficulty and size
    private static double difficulty = EASY;
    private static int size = SMALL; 
    
    /**
     * Main method for the project
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {    
        //calls method to load the images to memory
        UIManager.loadImages();
        //calls method to load sounds to memory
        SoundManager.loadSounds();
        //calls method to start a new game
        newGame();                
    }
    
    /**
     * Method to start a new minesweeper game.
     * asks GameLogic to make a new game grid and place bomb and safe tiles then 
     * asks UIManager to clear the board then add empty tiles
     */
    public static void newGame(){
        //resets game then places bomb and safe tiles again
        GameLogic.newGame(size, difficulty);
        //clears jLabel with labels then 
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

