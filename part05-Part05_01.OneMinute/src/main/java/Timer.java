/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class Timer {
    
    private ClockHand hundredthOfSec;
    private ClockHand second;
    
    public Timer() {
        this.hundredthOfSec = new ClockHand(100);
        this.second = new ClockHand(60);
    }
    
    public void advance() {
        hundredthOfSec.advance();
        
        if (hundredthOfSec.value() == 0) {
            second.advance();
        } 
    }
    
    public String toString() {
        return second + ":" + hundredthOfSec;
    }
}
