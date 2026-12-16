/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import javax.swing.JLabel;
import labels.LabelGrid;
/**
 *
 * @author a.kargin
 */
public class UIManager {
    private static UI ui = new UI();
    
    public static int gridHeight(){
        return ui.gridHeight();        
    }
    
    public static int gridWidth(){
        return ui.gridWidth();
    }
    
    public static void addLabel(JLabel label){
        ui.addLabel(label);
    }
    
    public static void reset(){
        GameTimer.reset();
        ui.reset();      
    }
    
    public static void startTimer(){
        GameTimer.start();
    }
    
    public static void refresh(){
        ui.refresh();
    }
    
    public static void setIcon(int row, int column, int index){
        LabelGrid.setIcon(row, column, index);
    }
    
    public static void updateCounter(int count){
        ui.updateCounter(count);
    }
    
    public static void updateTimer(int time){
        ui.updateTimer(time);
    }
    
    public static void won(){
        ui.won();
        GameTimer.stop();
    }
    
    public static void lost(){
        ui.lost();
        GameTimer.stop();
    }        
}
