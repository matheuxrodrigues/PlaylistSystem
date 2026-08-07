package playlistsystem.test;

import playlistsystem.service.PlaylistService;

public class PlaylistTest {
    public static void main(String[] args) {
        PlaylistService service = new PlaylistService();
        service.start();
    }
}
