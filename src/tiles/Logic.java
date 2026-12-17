/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiles;

import labels.LabelGrid;
import static tiles.TileGrid.isBomb;
import static tiles.TileGrid.isFlag;
import static tiles.TileGrid.size;
import ui.UIManager;

/**
 *
 * @author a.kargin
 */
public class Logic extends TileGrid{
    
    protected static boolean firstClick = true;
    protected static boolean disabled = false;  
    
    public static void newGame(final int SIZE, final double DIFFICULTY) {         
        newGrid(SIZE, DIFFICULTY);
        
        size = SIZE;
        difficulty = DIFFICULTY;
        bombAmount = (int) (size * size * difficulty);
        flagAmount = 0;

        firstClick = true;
        disabled = false;       

        updateCounter();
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

        if (isBomb(row, column)) {
            lost(row, column);
            return;
        }        
        if (state(row, column) == flagsAround(row, column) && !isHidden(row, column) && !isEmpty(row, column)) {
            numberClear(row, column);            
        }   
        
        firstClick = false;
        
        startTimer();
        clear(row, column);
        checkWin();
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

        startTimer();
        updateCounter();        
    }
    
    private static void clear(int row, int column) {
        if (invalidLocation(row, column)) {
            return;
        }

        if (!isHidden(row, column)) {
            return;
        }

        if (isFlag(row, column) && !firstClick) {
            return;
        }

        UIManager.setIcon(row, column, state(row, column));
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
    
    private static void numberClear(int row, int column) {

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
    
    
    
    private static void lost(int bombRow, int bombColumn) {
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
    
    private static void won(){
        disabled = true;
        
        UIManager.won();
    }
    
    private static void checkWin() {                
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {                
                if (isHidden(row, column) && !isBomb(row, column)){
                    return;
                }            
            }
        }
        
        won();
    }
    
    private static void startTimer(){
        UIManager.startTimer();
    }
    
    private static void updateCounter() {
        UIManager.updateCounter(bombAmount - flagAmount);
    }  
}
