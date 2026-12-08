/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiles;

/**
 *
 * @author a.kargin
 */
public class Tile {
    //states
    public static final int BOMB = -1;
    public static final int EMPTY = 0;
    public static final int ONE = 1;
    public static final int TWO = 2;
    public static final int THREE = 3;
    public static final int FOUR = 4;
    public static final int FIVE = 5;
    public static final int SIX = 6;
    public static final int SEVEN = 7;
    public static final int EIGHT = 8;                  
    
    private final int state;
    private boolean hidden;
    private boolean flagged;    
    
                
    
    public Tile( int state){
        this.state = state;
        this.hidden = true;
        this.flagged = false;                                
    }
                    
    public boolean isHidden(){        
        return this.hidden;
    }   
    
    public boolean isFlagged(){
        return this.flagged;
    }
               
    public boolean isEmpty(){
        return this.state == EMPTY;
    }
    
    public boolean isBomb(){
        return this.state == BOMB;
    }        
    
    public int state(){
        return this.state;
    }
    
    public void flag(){
        this.flagged = true;
    }
    
    public void unflag(){
        this.flagged = false;
    }
    
    public void reveal(){
        this.hidden = false;                
    }   
}
