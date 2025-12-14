public class ticket implements Price {
    private int quantity;
    private double totalPrice;

    public ticket(int quantity, movies movie, movieType type){
        this.quantity = quantity;
        this.totalPrice = quantity * (movie.getPrice() + type.getPrice());
        movie.seatsLeft(quantity);
    }

    public double getPrice(){
        return totalPrice;
    }

    public int getQuantity(){
        return quantity;
    }
}