package playlistsystem.domain;

public class Music {
    private String name;
    private String duration;
    private int year;
    private String artist;

    public Music(String name, String duration, int year, String artist) {
        this.name = name;
        this.duration = duration;
        this.year = year;
        this.artist = artist;
    }

    @Override
    public String toString() {
        return  "Nome: " + name + "\n" +
                "Duração: " + duration + "\n" +
                "Ano: " + year + "\n" +
                "Artista: " + artist;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
}