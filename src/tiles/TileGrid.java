package tiles;

import labels.LabelGrid;

/**
 *
 * @author a.kargin
 */
public class TileGrid {

    private static int size = 0;
    private static double difficulty = 0;
    private static int bombAmount = 0;

    private static Tile[][] tileGrid;
    private static boolean firstClick = true;
    private static boolean lost = false;

    public TileGrid() {}

    public static void newGrid(final int SIZE, final double DIFFICULTY) {
        size = SIZE;
        difficulty = DIFFICULTY;
        bombAmount = (int) (size * size * difficulty);

        firstClick = true;
        lost = false;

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

    public static void placeBombs(RandomLocation[] locations) {
        int row;
        int column;

        for (RandomLocation location : locations) {
            row = location.row();
            column = location.column();

            tileGrid[wrap(row)][wrap(column)] = new Tile(Tile.BOMB);
        }
    }

    public static void placeSafeTiles() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {                
                try {
                    if (tileGrid[wrap(row)][wrap(column)].isBomb()) {
                        continue;
                    }
                } catch (Exception e) {}
                                
                tileGrid[row][column] = new Tile(bombsAround(row, column));
            }
        }
    }

    private static int bombsAround(int row, int column) {
        int bombsAround = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {                
                try {
                    if (isBomb(row+i,column+j)) {
                        bombsAround++;
                    }
                } catch (Exception e) {
                }
            }
        }
        return bombsAround;
    }
    
    private static int flagsAround(int row, int column) {
        int flagsAround = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {                
                    if (isFlag(row+i,column+j)) {
                        flagsAround++;
                    }                
            }
        }
        return flagsAround;
    }

    public static void emptyClear(int row, int column) {
        if (!isHidden(row,column))return; 
        
        LabelGrid.setIcon(row, column, bombsAround(row, column));       
        reveal(row, column);
        
        if (!isEmpty(row,column))return;                         
        
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                emptyClear(wrap(row+i), wrap(column+j));
            }
        }
    }

    public static void numberClear(int row, int column) {         
        
        if (flagsAround(row, column) == state(row,column)) {
            for (int i = -1; i < 2; i++) {
                for (int j = -1; j < 2; j++) {
                    if (i == 0 && j == 0) continue;
                    
                    lClick(row, column);
                }
            }
        }
    }

    public static void rClick(int row, int column) {
        if (lost) {
            return;
        }
        if (!isHidden(row,column)) {
            return;
        }
        if (isFlag(row, column)) {
            tileGrid[row][column].unflag();
            LabelGrid.setIcon(row, column, LabelGrid.HIDDEN);
        } else {
            tileGrid[row][column].flag();
            LabelGrid.setIcon(row, column, LabelGrid.FLAG);
        }
    }

    public static void lClick(int row, int column) {
        if (lost) {
            return;
        }

        while (!tileGrid[row][column].isEmpty() && firstClick) {
            newGrid(size, difficulty);
        }

        firstClick = false;        

        if (isBomb(row,column)) {
            bombClicked();
            return;
        }
        if (isEmpty(row,column) && tileGrid[row][column].isHidden()) {
            emptyClicked(row , column);
            return;
        }        
        if(tileGrid[row][column].state() == flagsAround(row, column) && !tileGrid[row][column].isHidden()){
            numberClear(row, column);
            return;
        }
        emptyClear(row, column);
    }

    public static void bombClicked() {
        lost = true;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (tileGrid[row][column].isBomb()) {
                    LabelGrid.setIcon(row, column, LabelGrid.BOMB);
                }
            }
        }
    }  
    
    public static void emptyClicked(int row, int column){
        emptyClear(row, column);
    }
    
    public static void numberClicked(){
        
    }
    
    private static int wrap(int x){
        if (x<0)return 0;
        if (x>= size)return size-1;
        return x;
    }        
    
    private static boolean isBomb(int row, int column){
        return tileGrid[row][column].isBomb();
    }
    
    private static boolean isEmpty(int row, int column){
        return tileGrid[row][column].isEmpty();
    }
        
    private static boolean isHidden(int row, int column){
        return tileGrid[row][column].isHidden();
    }
    
    private static boolean isFlag(int row, int column){
        if (invalidLocation(row,column))return false;
        return tileGrid[row][column].isFlagged();
    }
    
    private static int state(int row, int column){
        return tileGrid[row][column].state();
    }
    
    private static void reveal(int row, int column){
        tileGrid[row][column].reveal();
    }
    
    private static boolean invalidLocation(int row, int column){
        if (row < 0 || row >= size) return true;
        if (column < 0 || column >= size) return true;
        return false;
    }
}
