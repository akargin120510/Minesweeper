/** Required package class namespace */
package minesweeper;

import tiles.TileGrid;
import ui.UI;

/*
 * Main - MineSweeper
 * 
 * @author Andrei
 * @since Dec 1, 2026
*/
public class Main
{    
    /**
     * Main method for the project
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Game game1 = new Game();
        game1.start();
    }
}

