/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package andreikarginminesweeper;

/**
 *
 * @author a.kargin
 */
public class Location {
    private int row;
    private int column;
    
    public Location (int max){
        this.row = random(max);
        this.column = random(max);
    }                 
    
    public boolean equals(Location location){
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
