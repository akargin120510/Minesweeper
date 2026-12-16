/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 *
 * @author a.kargin
 */
public class GameTimer {
    private static int seconds = 0;      
    
    private static ActionListener tick = e -> {
            seconds++;           
            UIManager.updateTimer(seconds);
        };
    
    private static Timer timer = new Timer(1000, tick);
     
    public static void start(){
        timer.start();
    }
    
    public static void stop(){
        timer.stop();
    }
    
    public static void reset(){        
        seconds = 0;
        UIManager.updateTimer(seconds);
        timer.stop();
    }
}
