
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static MovieManager movieManager = new MovieManager();

    static MusicManager musicManager = new MusicManager();

    static RecommendationEngine recommendationEngine =
        new RecommendationEngine();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       MOVIE & MUSIC HUB");
            System.out.println("================================");

            System.out.println("1. Movie Management");
            System.out.println("2. Movie Ratings");
            System.out.println("3. Movie Recommendations");
            System.out.println("4. Music Library");
            System.out.println("5. Playlist Management");
            System.out.println("6. Favourites");
            System.out.println("7. View All Entertainment");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    movieMenu();
                    break;

                case 2:
                    ratingMenu();
                    break;

                case 3:
                    recommendationMenu();
                    break;

                case 4:
                    musicMenu();
                    break;

                case 5:
                    playlistMenu();
                    break;

                case 6:
                    musicManager.showFavourites();
                    break;

                case 7:
                    System.out.println("\n--- ALL MOVIES ---");
                    movieManager.viewMovies();

                    System.out.println("\n--- ALL SONGS ---");
                    musicManager.viewSongs();
                    break;

                case 8:
                    System.out.println("Thank you for using Movie & Music Hub!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }

    // Movie management menu
    public static void movieMenu() {

        System.out.println("\n--- MOVIE MANAGEMENT ---");
        System.out.println("1. Add Movie");
        System.out.println("2. View Movies");
        System.out.println("3. Search Movie");

        int choice = readInt();

        switch (choice) {

            case 1:

                System.out.print("Movie name: ");
                String name = sc.nextLine();

                System.out.print("Genre: ");
                String genre = sc.nextLine();

                System.out.print("Release year: ");
                int year = readInt();

                System.out.print("Initial rating (0-10): ");
                double rating = readDouble();

                if (rating < 0 || rating > 10) {
                    System.out.println("Invalid rating.");
                    break;
                }

                movieManager.addMovie(
                    new Movie(name, genre, year, rating)
                );

                break;

            case 2:
                movieManager.viewMovies();
                break;

            case 3:

                System.out.print("Enter movie name: ");
                movieManager.searchMovie(sc.nextLine());
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Movie rating menu
    public static void ratingMenu() {

        System.out.println("\n--- MOVIE RATINGS ---");

        System.out.println("1. Rate Movie");
        System.out.println("2. View Top Rated Movies");

        int choice = readInt();

        switch (choice) {

            case 1:

                System.out.print("Enter movie name: ");
                String name = sc.nextLine();

                System.out.print("Enter rating (0-10): ");
                double rating = readDouble();

                movieManager.rateMovie(name, rating);
                break;

            case 2:
                movieManager.topRatedMovies();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Movie recommendation menu
    public static void recommendationMenu() {

        System.out.print("Enter your favourite genre: ");

        String genre = sc.nextLine();

        recommendationEngine.recommend(movieManager, genre);
    }

    // Music library menu
    public static void musicMenu() {

        System.out.println("\n--- MUSIC LIBRARY ---");

        System.out.println("1. Add Song");
        System.out.println("2. View Songs");
        System.out.println("3. Search Song");
        System.out.println("4. Add Song to Favourites");

        int choice = readInt();

        switch (choice) {

            case 1:

                System.out.print("Song name: ");
                String name = sc.nextLine();

                System.out.print("Artist: ");
                String artist = sc.nextLine();

                System.out.print("Album: ");
                String album = sc.nextLine();

                musicManager.addSong(
                    new Song(name, artist, album)
                );

                break;

            case 2:
                musicManager.viewSongs();
                break;

            case 3:

                System.out.print("Song name: ");
                musicManager.searchSong(sc.nextLine());
                break;

            case 4:

                System.out.print("Song name: ");
                musicManager.markFavourite(sc.nextLine());
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Playlist management menu
    public static void playlistMenu() {

        System.out.println("\n--- PLAYLIST MANAGEMENT ---");

        System.out.println("1. Create Playlist");
        System.out.println("2. Add Song to Playlist");
        System.out.println("3. View Playlist");
        System.out.println("4. Remove Song");
        System.out.println("5. Shuffle Playlist");

        int choice = readInt();

        switch (choice) {

            case 1:

                System.out.print("Playlist name: ");
                musicManager.createPlaylist(sc.nextLine());
                break;

            case 2:

                System.out.print("Playlist name: ");
                String playlist = sc.nextLine();

                System.out.print("Song name: ");
                String song = sc.nextLine();

                musicManager.addSongToPlaylist(playlist, song);
                break;

            case 3:

                System.out.print("Playlist name: ");
                musicManager.viewPlaylist(sc.nextLine());
                break;

            case 4:

                System.out.print("Playlist name: ");
                String pName = sc.nextLine();

                System.out.print("Song name: ");
                String sName = sc.nextLine();

                musicManager.removeSongFromPlaylist(pName, sName);
                break;

            case 5:

                System.out.print("Playlist name: ");
                musicManager.shufflePlaylist(sc.nextLine());
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Read integer safely
    public static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Read decimal safely
    public static double readDouble() {

        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.print("Enter a finite number: ");

            } catch (NumberFormatException e) {
                System.out.print("Enter a valid rating: ");
            }
        }
    }
}
