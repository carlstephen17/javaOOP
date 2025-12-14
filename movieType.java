public class movieType implements Price {
    private String movieType;
    private int additionalCost;

    public movieType(String movieType, int additionalCost){
        this.movieType = movieType;
        this.additionalCost = additionalCost;
    }

    public String getMovieType(){
        return movieType;
    }

    public void setMovieType(String movieType){
        this.movieType = movieType;
    }

    public double getPrice(){
        return additionalCost;
    }

    // Add this to print details
    public void movieTypeDetails() {
        System.out.println("Type: " + movieType + " - Additional Cost: " + additionalCost);
    }
}

class MovieType {
    private movieType[] movieTypeList;

    public MovieType(movieType... movieTypeList){
        this.movieTypeList = movieTypeList;
    }

    public void movieTypeDetails(){
        for(int i = 0; i < movieTypeList.length; i++){
            System.out.println("Movie Type #" + (i+1));
            movieTypeList[i].movieTypeDetails();
            System.out.println("----------------------");
        }
    }
}
