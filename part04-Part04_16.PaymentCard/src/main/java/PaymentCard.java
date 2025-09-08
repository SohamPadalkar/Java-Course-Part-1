/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class PaymentCard {

    private double balance;

    public PaymentCard(double initialBalance) {
        this.balance = initialBalance;
    }

    public String toString() {
        return "The card has a balance of " + balance + " euros";
    }

    public void eatHeartily() {
        if (balance >= 4.60) {
            this.balance -= 4.60;
        }

    }

    public void eatAffordably() {
        
        if (balance >= 2.60) {
            this.balance -= 2.60;
        }
        
    }
    
    public void addMoney(double topUp) {
        if ((balance + topUp) < 150 && topUp >= 0) {
            this.balance += topUp;
        } else if (topUp >= 0) {
            this.balance = 150;
        }
        
    }
}
