package playlistsystem.domain;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private final List<Music> musics = new ArrayList<>();

    public List<Music> getMusics() {
        return musics;
    }
}
