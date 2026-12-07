/** Required package class namespace */
package andreikarginminesweeper;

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
      //TileGrid tilegrid = new TileGrid();
      TileGrid.newGrid();
      TileGrid.clicked(0, 0);
      TileGrid.clicked(0, 1);
      TileGrid.clicked(0, 2);
      TileGrid.clicked(0, 3);
      TileGrid.clicked(0, 4);
      TileGrid.clicked(0, 5);
      TileGrid.clicked(0, 6);
      TileGrid.clicked(0, 7);
      TileGrid.clicked(0, 8);
      TileGrid.clicked(0, 9);
      TileGrid.clicked(2, 8);
      
      UI ui = new UI();      
    }
}

