
public class Apartment {

    private int rooms;
    private int squares;
    private int princePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.princePerSquare = pricePerSquare;
    }
    
    public boolean largerThan(Apartment compared) {
        if (this.squares > compared.squares) {
            return true;
        } else {
            return false;
        }
    }
    
    public int priceDifference(Apartment compared) {
        int totalPrice = this.princePerSquare * this.squares;
        int compPrice  = compared.princePerSquare * compared.squares;
        
        if (totalPrice > compPrice) {
            return totalPrice - compPrice;
        } else {
            return compPrice - totalPrice;
        }
    }
    
    public boolean moreExpensiveThan(Apartment compared) {
        if (this.princePerSquare > compared.princePerSquare) {
            return true;
        } else {
            return false;
        }
    } 

}
