
public class Statistics {
    
    private int count;
    private int sum;

    // The constructor initializes the object's state
    public Statistics() {
        this.count = 0;
        this.sum = 0;
    }

    // Adds a new number, updating the count and sum
    public void addNumber(int number) {
        this.count++;
        this.sum += number;
    }

    // Returns the count of numbers added
    public int getCount() {
        return this.count;
    }

    // Returns the sum of numbers added
    public int sum() {
        return this.sum;
    }

    // Returns the average of numbers added
    public double average() {
        // Avoid division by zero if no numbers have been added
        if (this.count == 0) {
            return 0.0;
        }
        // Cast sum to double to ensure floating-point division
        return (double) this.sum / this.count;
    }
}
