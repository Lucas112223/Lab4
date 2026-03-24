public class StreamPlayer extends MediaPlayer {

    private Podcast podcast;

    public StreamPlayer() {
        super();
        this.podcast = null;
    }

    public Podcast getPodcast() {
        return podcast;
    }

    public void setPodcast(Podcast podcast) {
        this.podcast = podcast;
    }

    @Override
    public String whatsPlaying() {
        return "Stream Player: " + podcast.getTitle();
    }
}
