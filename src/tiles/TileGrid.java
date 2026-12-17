package tiles;

import labels.LabelGrid;

/**
 *
 * @author a.kargin
 */
public class TileGrid {

    protected static int size = 0;
    protected static double difficulty = 0;
    protected static int bombAmount = 0;
    protected static int flagAmount = 0;

    private static Tile[][] tileGrid;
     

    public static void newGrid(final int SIZE, final double DIFFICULTY) {
        size = SIZE;
        difficulty = DIFFICULTY;
        bombAmount = (int) (size * size * difficulty);
        flagAmount = 0;

        tileGrid = new Tile[size][size];

        placeBombs(bombLocations());
        placeSafeTiles();       
    }        
    
    

    private static RandomLocation[] bombLocations() {
        RandomLocation[] locations = new RandomLocation[bombAmount];

        for (int i = 0; i < bombAmount; i++) {
            locations[i] = new RandomLocation(size);

            for (int j = 0; j < i; j++) {
                if (locations[i].equals(locations[j])) {
                    i--;
                    break;
                }
            }
        }
        return locations;
    }

    private static void placeBombs(RandomLocation[] locations) {
        for (RandomLocation loc : locations) {
            tileGrid[loc.row()][loc.column()] = new Tile(Tile.BOMB);
        }
    }

    private static void placeSafeTiles() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (isNull(row, column)) {
                    tileGrid[row][column] = new Tile(bombsAround(row, column));
                }
            }
        }
    }

    private static int bombsAround(int row, int column) {
        int bombsAround = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (isBomb(row + i, column + j)) {
                    bombsAround++;
                }
            }
        }
        return bombsAround;
    }
    

    

    


    

    
    
    

    

    protected static boolean isBomb(int row, int column) {
        if (invalidLocation(row, column)) {
            return false;
        }
        if (tileGrid[row][column] == null) {
            return false;
        }
        return tileGrid[row][column].isBomb();
    }

    protected static boolean isEmpty(int row, int column) {
        return tileGrid[row][column].isEmpty();
    }

    protected static boolean isHidden(int row, int column) {
        return tileGrid[row][column].isHidden();
    }

    protected static boolean isFlag(int row, int column) {
        if (invalidLocation(row, column)) {
            return false;
        }
        return tileGrid[row][column].isFlagged();
    }

    protected static boolean isNull(int row, int column) {
        return tileGrid[row][column] == null;
    }

    protected static int state(int row, int column) {
        return tileGrid[row][column].state();
    }

    protected static void reveal(int row, int column) {
        tileGrid[row][column].reveal();
    }

    protected static void flag(int row, int column) {
        tileGrid[row][column].flag();
        LabelGrid.setIcon(row, column, LabelGrid.FLAG);
        flagAmount++;
    }

    protected static void unflag(int row, int column) {
        tileGrid[row][column].unflag();
        LabelGrid.setIcon(row, column, LabelGrid.HIDDEN);
        flagAmount--;
    }                 

    protected static boolean invalidLocation(int row, int column) {
        return row < 0 || row >= size || column < 0 || column >= size;
    }
}
