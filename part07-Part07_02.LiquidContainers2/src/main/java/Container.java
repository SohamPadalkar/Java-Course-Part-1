/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class Container {
    
    private int volume;
    private final int maxVolume = 100;
    
    public Container() {
        this.volume = 0;
    }
    
    public int contains() {
        return volume;
    }
    
    public void add(int amount) {
        
        if (amount >= 0) {
            this.volume += amount;
            if (this.volume > this.maxVolume) {
                this.volume = this.maxVolume;
            }
        } 
    }
    
    public void remove(int amount) {
    
        if (amount >= 0) {
            this.volume -= amount;
            
            if (this.volume < 0) {
                this.volume = 0;
            }
        }
    }
    
    public String toString() {
        return this.volume + "/" + this.maxVolume;
    }
}
