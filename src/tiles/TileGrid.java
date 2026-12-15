package tiles;

import ui.UIManager;
import labels.LabelGrid;

/**
 *
 * @author a.kargin
 */
public class TileGrid {

    private static int size = 0;
    private static double difficulty = 0;
    private static int bombAmount = 0;
    private static int flagAmount = 0;

    private static Tile[][] tileGrid;
    private static boolean firstClick = true;
    private static boolean disabled = false;

    public TileGrid() {
    }

    public static void newGrid(final int SIZE, final double DIFFICULTY) {
        size = SIZE;
        difficulty = DIFFICULTY;
        bombAmount = (int) (size * size * difficulty);
        flagAmount = 0;

        firstClick = true;
        disabled = false;

        tileGrid = new Tile[size][size];

        placeBombs(bombLocations());
        placeSafeTiles();
        updateCounter();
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

    public static void placeBombs(RandomLocation[] locations) {
        for (RandomLocation loc : locations) {
            tileGrid[loc.row()][loc.column()] = new Tile(Tile.BOMB);
        }
    }

    public static void placeSafeTiles() {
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

    private static int flagsAround(int row, int column) {
        int flagsAround = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (isFlag(row + i, column + j)) {
                    flagsAround++;
                }
            }
        }
        return flagsAround;
    }

    public static void clear(int row, int column) {
        if (invalidLocation(row, column)) {
            return;
        }

        if (!isHidden(row, column)) {
            return;
        }

        if (isFlag(row, column) && !firstClick) {
            return;
        }

        UIManager.setIcon(row, column, bombsAround(row, column));
        reveal(row, column);

        if (!isEmpty(row, column)) {
            return;
        }

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                clear(row + i, column + j);
            }
        }
    }

    public static void numberClear(int row, int column) {

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (isFlag(row + i, column + j)) {
                    continue;
                }
                if (isBomb(row + i, column + j)) {
                    lost(row + i, column + j);
                    continue;
                }

                clear(row + i, column + j);
            }
        }
    }

    public static void rClick(int row, int column) {
        if (disabled) {
            return;
        }
        if (!isHidden(row, column)) {
            return;
        }
        if (isFlag(row, column)) {
            unflag(row, column);
        } else {
            flag(row, column);
        }

        updateCounter();
        checkWin();
    }

    public static void lClick(int row, int column) {
        if (disabled) {
            return;
        }
        if (isFlag(row, column)) {
            return;
        }

        while (!isEmpty(row, column) && firstClick) {
            newGrid(size, difficulty);
        }

        firstClick = false;

        if (isBomb(row, column)) {
            lost(row, column);
            return;
        }
        if (isEmpty(row, column) && isHidden(row, column)) {
            clear(row, column);
            return;
        }
        if (state(row, column) == flagsAround(row, column) && !isHidden(row, column)) {
            numberClear(row, column);
            return;
        }
        clear(row, column);
        checkWin();
    }

    public static void lost(int bombRow, int bombColumn) {
        disabled = true;
        
        UIManager.lost();

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (isBomb(row, column)) {
                    LabelGrid.setIcon(row, column, LabelGrid.BOMB);
                    continue;
                }

                if (isFlag(row, column)) {
                    LabelGrid.setIcon(row, column, LabelGrid.BADFLAG);
                }
            }
        }

        LabelGrid.setIcon(bombRow, bombColumn, LabelGrid.BOMBPRESSED);
    }
    
    public static void won(){
        disabled = true;
        
        UIManager.won();
        
        System.out.println("won");
    }

    public static void checkWin() {
        if (bombAmount != flagAmount) {
            return;
        }
        
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (isFlag(row,column) && !isBomb(row, column)) {
                    return;
                }                
                if (!isFlag(row,column) && isBomb(row, column)) {
                    return;
                }
                if (isHidden(row, column) && !isBomb(row, column)){
                    return;
                }            
            }
        }
        
        won();
    }

    private static boolean isBomb(int row, int column) {
        if (invalidLocation(row, column)) {
            return false;
        }
        if (tileGrid[row][column] == null) {
            return false;
        }
        return tileGrid[row][column].isBomb();
    }

    private static boolean isEmpty(int row, int column) {
        return tileGrid[row][column].isEmpty();
    }

    private static boolean isHidden(int row, int column) {
        return tileGrid[row][column].isHidden();
    }

    private static boolean isFlag(int row, int column) {
        if (invalidLocation(row, column)) {
            return false;
        }
        return tileGrid[row][column].isFlagged();
    }

    private static boolean isNull(int row, int column) {
        return tileGrid[row][column] == null;
    }

    private static int state(int row, int column) {
        return tileGrid[row][column].state();
    }

    private static void reveal(int row, int column) {
        tileGrid[row][column].reveal();
    }

    private static void flag(int row, int column) {
        tileGrid[row][column].flag();
        LabelGrid.setIcon(row, column, LabelGrid.FLAG);
        flagAmount++;
    }

    private static void unflag(int row, int column) {
        tileGrid[row][column].unflag();
        LabelGrid.setIcon(row, column, LabelGrid.HIDDEN);
        flagAmount--;
    }

    private static void updateCounter() {
        UIManager.updateCounter(bombAmount - flagAmount);
    }

    private static boolean invalidLocation(int row, int column) {
        return row < 0 || row >= size || column < 0 || column >= size;
    }
}
