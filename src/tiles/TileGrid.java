/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiles;

/**
 *
 * @author a.kargin
 */
public class TileGrid {
    public static final double EASY = 0.12;
    public static final double NORMAL = 0.15;
    public static final double HARD = 0.20;        
    
    public static final int SMALL = 10;
    public static final int MEDIUM = 20;
    public static final int LARGE = 30; 
    
    private static int size = SMALL;
    private static double density = EASY;
    private static int bombAmount = 10;    
    
    private static Tile[][] tileGrid;
    private static boolean firstClick = true;
    private static boolean lost = false;   
    
    public TileGrid(){
        
    }                    
    
    public static void newGrid(){
        firstClick = true;
        tileGrid = new Tile[size][size];   
        bombAmount = (int)(size*size*density);
        
        RandomLocation[] locations = bombLocations();
        placeBombs(locations);
        placeSafeTiles();
    }        
    
    private static RandomLocation[] bombLocations(){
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
    
    public static void placeBombs(RandomLocation[] locations){
        int row = -1;
        int column = -1;
        
        for (RandomLocation location:locations) {
            row = location.row();
            column = location.column();
            
            tileGrid[row][column] = new Tile(row,column,Tile.BOMB);
        }
    }
    
    public static void placeSafeTiles(){
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                try {
                    if (tileGrid[row][column].isBomb()) {
                    continue;
                }
                } catch (Exception e) {
                }
                
                tileGrid[row][column] = new Tile (row,column,bombsAround(row, column));
            }
        }
    }
    
    private static int bombsAround(int row, int column){
        int bombsAround = 0;
        
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                try {
                    if (tileGrid[row+i][column+j].isBomb()){
                        bombsAround ++;
                    }
                } catch (Exception e) {
                }
            }
        }
        
        return bombsAround;
    }
    
    public static void emptyClear(int row, int column){        
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                tileGrid[row+i][column+j].reveal();
                
                if (tileGrid[row+i][column+j].isEmpty() && tileGrid[row+i][column+j].isVisible()) {
                    emptyClear(row+i, column+j);
                }
            }
        }
    }
    
    public static void numberClear(int row, int column){
        int bombCount = bombsAround(row, column);            
                
        if (bombCount != tileGrid[row][column].getState()) {
            return;
        }
        
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                clicked(row+i, column+j);
            }
        }
    }        
    
    public static void flagged(int row, int column){
        boolean visible = tileGrid[row][column].isVisible();
        
        if (!visible) {
            tileGrid[row][column].toggleFlag();
        }
    }
    
    public static void clicked(int row, int column){                
        while (!tileGrid[row][column].isEmpty() && firstClick){
            newGrid();
        }
        
        if (lost) {
            return;
        }
        
        firstClick = false;
        tileGrid[row][column].reveal();
        
        if (tileGrid[row][column].isBomb()) {
            bombClicked(row,column);
        }
        
        else if (tileGrid[row][column].isEmpty()){
            
        }
    }
    
    public static void bombClicked(int row, int column){
        lost = true;
        System.out.println("BOMB"+row+column);
        //go through matrix and find pictures
    }
    
    public static void numberClicked(int state){
        //else do stuff
    }                        
}
