public class movies implements Price {
    private String movieName;
    private double moviePrice;
    private int availableSeats;

    // Correct constructor
    public movies(String movieName, double moviePrice, int availableSeats) {
        this.movieName = movieName;
        this.moviePrice = moviePrice;
        this.availableSeats = availableSeats;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public double getPrice() {
        return moviePrice;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void seatsLeft(int quantity){
        availableSeats -= quantity;
    }


    public void movieDetails() {
        System.out.println("Movie: " + getMovieName());
        System.out.println("Price: " + getPrice());
        System.out.println("Available Seats: " + getAvailableSeats());
        System.out.println("----------------------");
    }
}

// Container class for multiple movies
class Movies {
    private movies[] movieList;

    public Movies(movies... movieList) {
        this.movieList = movieList;
    }

    public void movieDetails() {
        for(int i = 0; i < movieList.length; i++) {
            System.out.println("Movie #" + (i+1));
            movieList[i].movieDetails();
        }
    }
}
