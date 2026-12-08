
import java.util.ArrayList;

public class MusicManager {

    private ArrayList<Song> songs = new ArrayList<>();

    private ArrayList<Playlist> playlists = new ArrayList<>();

    public void addSong(Song song) {
        songs.add(song);
        System.out.println("Song added successfully!");
    }

    public void viewSongs() {

        for (Song song : songs) {
            song.display();
        }

        if (songs.isEmpty()) {
            System.out.println("No songs available.");
        }
    }

    public void searchSong(String name) {

        boolean found = false;

        for (Song song : songs) {

            if (song.getName().equalsIgnoreCase(name)) {
                song.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Song not found.");
        }
    }

    public void createPlaylist(String name) {

        for (Playlist playlist : playlists) {
            if (playlist.getPlaylistName().equalsIgnoreCase(name)) {
                System.out.println("Playlist already exists.");
                return;
            }
        }

        playlists.add(new Playlist(name));
        System.out.println("Playlist created!");
    }

    public void addSongToPlaylist(String playlistName, String songName) {

        Playlist selectedPlaylist = null;
        Song selectedSong = null;

        for (Playlist playlist : playlists) {
            if (playlist.getPlaylistName().equalsIgnoreCase(playlistName)) {
                selectedPlaylist = playlist;
                break;
            }
        }

        for (Song song : songs) {
            if (song.getName().equalsIgnoreCase(songName)) {
                selectedSong = song;
                break;
            }
        }

        if (selectedPlaylist != null && selectedSong != null) {
            selectedPlaylist.addSong(selectedSong);
        } else {
            System.out.println("Song or playlist not found.");
        }
    }

    public void viewPlaylist(String name) {

        for (Playlist playlist : playlists) {
            if (playlist.getPlaylistName().equalsIgnoreCase(name)) {
                playlist.displayPlaylist();
                return;
            }
        }

        System.out.println("Playlist not found.");
    }

    public void removeSongFromPlaylist(String playlistName,
                                       String songName) {

        for (Playlist playlist : playlists) {
            if (playlist.getPlaylistName().equalsIgnoreCase(playlistName)) {
                playlist.removeSong(songName);
                return;
            }
        }

        System.out.println("Playlist not found.");
    }

    public void shufflePlaylist(String name) {

        for (Playlist playlist : playlists) {
            if (playlist.getPlaylistName().equalsIgnoreCase(name)) {
                playlist.shuffle();
                playlist.displayPlaylist();
                return;
            }
        }

        System.out.println("Playlist not found.");
    }

    public void showFavourites() {

        boolean found = false;

        for (Song song : songs) {
            if (song.isFavourite()) {
                song.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No favourite songs.");
        }
    }

    public void markFavourite(String name) {

        for (Song song : songs) {
            if (song.getName().equalsIgnoreCase(name)) {
                song.setFavourite(true);
                System.out.println("Added to favourites!");
                return;
            }
        }

        System.out.println("Song not found.");
    }
}
