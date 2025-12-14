public class Summary {
    private movies movie;
    private movieType type;
    private ticket ticket;
    private double payment;

    public Summary(movies movie, movieType type, ticket ticket, double payment) {
        this.movie = movie;
        this.type = type;
        this.ticket = ticket;
        this.payment = payment;
    }

    public void summaryDetails() {
        System.out.println("\n===== Purchase Summary =====");
        System.out.println("Movie: " + movie.getMovieName());
        System.out.println("Type: " + type.getMovieType());
        System.out.println("Tickets: " + ticket.getQuantity());
        System.out.println("Seats Left: " + movie.getAvailableSeats());
        System.out.println("Total Price: ₱" + ticket.getPrice());
        System.out.println("Payment: ₱" + payment);
        System.out.println("Change: ₱" + (payment - ticket.getPrice()));
        System.out.println("============================");
    }
}
