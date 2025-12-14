import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create movies 
        movies[] movieList = {
            new movies("Avengers Endgame", 250, 5),
            new movies("Avengers Infinity War", 200, 0),
            new movies("Final Destination", 250, 0),
            new movies("John Wick 4", 150, 2),
            new movies("No Time To Die", 120, 3)
        };

        // Create movie types 
        movieType[] typeList = {
            new movieType("IMAX", 100),
            new movieType("3D", 200),
            new movieType("IMAX 3D", 250)
        };
    while(true){
        System.out.print("Type anything to continue or type 'esc' to exit: ");
        String keyboardInput = scanner.next();
            if(keyboardInput.equalsIgnoreCase("esc")){
            System.out.println("Exiting program...");
            break;
    }
        // Select Movie 
        movies selectedMovie = null;
        while (selectedMovie == null) {
            System.out.println("\nMovies:");
            for (int i = 0; i < movieList.length; i++) {
                System.out.println((i+1) + ". " + movieList[i].getMovieName() + " — ₱" + movieList[i].getPrice() + " " + "(Seats: " + movieList[i].getAvailableSeats() + ")");
            }
            System.out.print("Select a movie: ");
            int choice = scanner.nextInt();

            if (choice < 1 || choice > movieList.length) continue;

            selectedMovie = movieList[choice - 1];

            if (selectedMovie.getAvailableSeats() == 0) {
                System.out.println("No seats available for this movie.");
                selectedMovie = null;
            }
        }

        // Select Movie Type 
        movieType selectedType = null;
        while (selectedType == null) {
            System.out.println("\nMovie Types:");
            for (int i = 0; i < typeList.length; i++) {
                System.out.println((i+1) + ". " + typeList[i].getMovieType() +
                        " (Extra Cost: ₱" + typeList[i].getPrice() + ")");
            }
            System.out.print("Select a type: ");
            int choice = scanner.nextInt();

            if (choice < 1 || choice > typeList.length) continue;

            selectedType = typeList[choice - 1];
        }

        // Enter number of tickets 
        int numTickets = 0;
        while (numTickets < 1) {
            System.out.print("\nEnter number of tickets: ");
            numTickets = scanner.nextInt();

            if (numTickets < 1) {
                System.out.println("Must buy at least 1 ticket.");
            } else if (numTickets > selectedMovie.getAvailableSeats()) {
                System.out.println("Not enough seats. Available: " + selectedMovie.getAvailableSeats());
                numTickets = 0;
            }
        }

        //  Create Ticket 
        ticket t = new ticket(numTickets, selectedMovie, selectedType);

        double payment = 0.0;
        while(true){
            System.out.println("Total Price: " + t.getPrice());
            System.out.print("Enter your payment: ");
            payment = scanner.nextDouble();

            if(payment < t.getPrice()){
                System.out.println("Payment is not enough!");
            } else {
                System.out.println("Payment Accepted. You paid: ₱" + t.getPrice());
                System.out.println("Change: " + Calculations.calculateChange(payment, t));
                break;
            }
        }
        // Summary Details 
        Summary summary = new Summary(selectedMovie, selectedType, t, payment);
        summary.summaryDetails();
    }
  }
}