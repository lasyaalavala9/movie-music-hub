
public class Movie {

    private String name;
    private String genre;
    private int year;
    private double rating;

    public Movie(String name, String genre,
                 int year, double rating) {

        this.name = name;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void display() {

        System.out.println("Movie: " + name);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating);
        System.out.println("---------------------");
    }
}
