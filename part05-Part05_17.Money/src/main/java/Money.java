
public class Money {

    private final int euros;
    private final int cents;

    public Money(int euros, int cents) {

        if (cents > 99) {
            euros = euros + cents / 100;
            cents = cents % 100;
        }

        this.euros = euros;
        this.cents = cents;
    }

    public int euros() {
        return this.euros;
    }

    public int cents() {
        return this.cents;
    }

    public Money plus(Money addition) {
        Money newMoney = new Money((this.euros + addition.euros), (this.cents + addition.cents));
        return newMoney;
    }

    public boolean lessThan(Money compared) {
        // Convert both money objects to their total value in cents for a reliable comparison
        int thisTotalCents = this.euros * 100 + this.cents;
        int comparedTotalCents = compared.euros * 100 + compared.cents;

        return thisTotalCents < comparedTotalCents;
    }

    public Money minus(Money decreaser) {
        // 1. Convert both values to total cents
        int thisInCents = this.euros * 100 + this.cents;
        int decreaserInCents = decreaser.euros * 100 + decreaser.cents;

        // 2. Check if the result would be negative. If so, return 0.
        if (thisInCents < decreaserInCents) {
            return new Money(0, 0);
        }

        // 3. Calculate the difference in cents
        int differenceInCents = thisInCents - decreaserInCents;

        // 4. Create a new Money object from the resulting cents.
        // The constructor will handle converting it back to euros and cents.
        int newEuros = differenceInCents / 100;
        int newCents = differenceInCents % 100;

        return new Money(newEuros, newCents);
    }

    public String toString() {
        String zero = "";
        if (this.cents < 10) {
            zero = "0";
        }

        return this.euros + "." + zero + this.cents + "e";
    }

}
