public class Calculations {
    // Calculate total price
    public static double totalPrice(ticket t){
        return t.getPrice();
    }

    // Calculate change
    public static double calculateChange(double payment, ticket t){
        return payment - t.getPrice();
    }
}
