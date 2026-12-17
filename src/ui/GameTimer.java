/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import minesweeper.UIManager;
import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 *
 * @author a.kargin
 */
public class GameTimer {
    private static final int MINTIME = 0;
    private static final int MAXTIME = 999;
    private static int seconds = MINTIME;      
    
    private static ActionListener tick = e -> {
            if (seconds<MAXTIME){
                seconds++;           
                UIManager.updateTimer(seconds);
            }
        };
    
    private static Timer timer = new Timer(1000, tick);
     
    public static void start(){
        timer.start();
    }
    
    public static void stop(){
        timer.stop();
    }
    
    public static void reset(){   
        timer.stop();
        seconds = MINTIME;
        UIManager.updateTimer(seconds);       
    }
}
