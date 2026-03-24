public class MediaPlayer {
    private int volume;
    private boolean muted;

    public MediaPlayer() {
        this.volume = 5;
        this.muted = false;
    }

    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
       if (volume >= 0 && volume <= 30){
           this.volume = volume;
       }
    }
    public boolean isMuted() {
        return muted;
    }

    public void setMuted(boolean muted) {
        this.muted = muted;
    }

    public void increaseVolume() {
        if (volume < 30) {
            volume++;
        }
    }

    public void decreaseVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public String whatsPlaying() {
        return "Nothing to play.";
    }

    @Override
    public String toString() {
        return "Volume: " + volume + "\n" + whatsPlaying();
    }

}
