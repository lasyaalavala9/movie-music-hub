
public class Song {

    private String name;
    private String artist;
    private String album;
    private boolean favourite;

    public Song(String name, String artist, String album) {

        this.name = name;
        this.artist = artist;
        this.album = album;
        this.favourite = false;
    }

    public String getName() {
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }

    public void display() {

        System.out.println("Song: " + name);
        System.out.println("Artist: " + artist);
        System.out.println("Album: " + album);
        System.out.println("Favourite: " + favourite);
        System.out.println("---------------------");
    }
}
