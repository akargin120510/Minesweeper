/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiles;

/**
 *
 * @author a.kargin
 */
public class RandomLocation {
    private final int row;
    private final int column;
    
    public RandomLocation (int max){
        this.row = random(max);
        this.column = random(max);
    }                 
    
    public boolean equals(RandomLocation location){
        return this.row == location.row && this.column == location.column;
    }
    
    public int row(){
        return this.row;
    }
    
    public int column(){
        return this.column;
    }
    
    private int random(int MAX){
        return (int)(Math.random()*MAX);                
    }
}
