
import java.util.ArrayList;
import java.util.Collections;

public class Playlist {

    private String playlistName;

    private ArrayList<Song> songs = new ArrayList<>();

    public Playlist(String playlistName) {
        this.playlistName = playlistName;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public void addSong(Song song) {
        songs.add(song);
        System.out.println("Song added to playlist!");
    }

    public void removeSong(String name) {

        boolean removed = songs.removeIf(
            song -> song.getName().equalsIgnoreCase(name)
        );

        if (removed) {
            System.out.println("Song removed!");
        } else {
            System.out.println("Song not found!");
        }
    }

    public void displayPlaylist() {

        System.out.println("\nPlaylist: " + playlistName);

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }

        for (Song song : songs) {
            song.display();
        }
    }

    public void shuffle() {
        Collections.shuffle(songs);
        System.out.println("Playlist shuffled!");
    }
}
