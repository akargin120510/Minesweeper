/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
    
    public TileGrid(){}                    
    
    public static void newGrid(final int SIZE, final double DIFFICULTY){
        size = SIZE;
        difficulty = DIFFICULTY; 
        bombAmount = (int)(size*size*difficulty); 
        
        firstClick = true;
        lost =false;
        
        tileGrid = new Tile[size][size];   
                               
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
        int row;
        int column;
        
        for (RandomLocation location:locations) {
            row = location.row();
            column = location.column();
            
            tileGrid[row][column] = new Tile(Tile.BOMB);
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
                
                tileGrid[row][column] = new Tile (bombsAround(row, column));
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
                
                if (tileGrid[row+i][column+j].isEmpty() && tileGrid[row+i][column+j].isHidden()) {
                    emptyClear(row+i, column+j);
                }
            }
        }
    }
    
    public static void numberClear(int row, int column){       
                
        if (bombsAround(row, column) != tileGrid[row][column].state()) {
            return;
        }
        
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                lClick(row+i, column+j);
            }
        }
    }        
    
    public static void rClick(int row, int column){
        if (lost) return;
        if (!tileGrid[row][column].isHidden())return;
        if (tileGrid[row][column].isFlagged())tileGrid[row][column].unflag();
        else tileGrid[row][column].flag();
    }
    
    public static void lClick(int row, int column){    
        if (lost)return;
        
        while (!tileGrid[row][column].isEmpty() && firstClick){
            newGrid(size, difficulty);
        }
                        
        firstClick = false;
        tileGrid[row][column].reveal();
        
        if (tileGrid[row][column].isBomb()) {
            bombClicked();
        }
        
        else if (tileGrid[row][column].isEmpty()){
            
        }
    }
    
    public static void bombClicked(){
        lost = true;
        
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (tileGrid[row][column].isBomb()){
                    LabelGrid.setIcon(row, column, LabelGrid.BOMB);
                    
                }                                
            }
        }
    }
    
    public static void numberClicked(int row, int column){
        int state = tileGrid[row][column].state();                
        
        tileGrid[row][column].reveal();
        LabelGrid.setIcon(row, column, state);                        
    }                        
}
