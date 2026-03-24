import java.util.ArrayList;
import java.util.List;

public class AppStart {
    public static void main(String[] args) {

        // ── Nível 1 ──
        System.out.println("=== Nível 1 ===");
        MediaPlayer mp = new MediaPlayer();
        System.out.println(mp);

        // ── Nível 4 – StreamPlayer (substituição: tipo estático MediaPlayer) ──
        System.out.println("\n=== Nível 4 – StreamPlayer ===");
        MediaPlayer streamPlayer = new StreamPlayer();

        List<Podcast> podcasts = new ArrayList<>();
        podcasts.add(new Podcast("O Homem que Mordeu o Cão"));
        podcasts.add(new Podcast("O CEO é o limite"));
        podcasts.add(new Podcast("Portugalex"));

        // Seleciona o primeiro podcast
        ((StreamPlayer) streamPlayer).setPodcast(podcasts.get(0));

        System.out.println(streamPlayer.whatsPlaying());

        // ── Nível 4 – LiveRadioPlayer (substituição: tipo estático MediaPlayer) ──
        System.out.println("\n=== Nível 4 – LiveRadioPlayer ===");
        MediaPlayer liveRadioPlayer = new LiveRadioPlayer();

        List<Station> stations = new ArrayList<>();
        stations.add(new Station(88.3, "KFM"));
        stations.add(new Station(93.2, "RFM"));
        stations.add(new Station(95.7, "Antena 1"));
        stations.add(new Station(97.4, "Rádio Comercial"));
        stations.add(new Station(101.9, "Orbital"));

        ((LiveRadioPlayer) liveRadioPlayer).setStationList(stations);

        // Aumenta o volume 3 vezes
        liveRadioPlayer.increaseVolume();
        liveRadioPlayer.increaseVolume();
        liveRadioPlayer.increaseVolume();

        // Avança dois canais, imprimindo whatsPlaying() a cada vez
        ((LiveRadioPlayer) liveRadioPlayer).nextStation();
        System.out.println(liveRadioPlayer.whatsPlaying());

        ((LiveRadioPlayer) liveRadioPlayer).nextStation();
        System.out.println(liveRadioPlayer.whatsPlaying());

        // ── Nível 5 ──
        System.out.println("\n=== Nível 5 ===");
        List<MediaPlayer> players = new ArrayList<>();
        players.add(mp);
        players.add(streamPlayer);
        players.add(liveRadioPlayer);

        for (MediaPlayer player : players) {
            System.out.println(player.whatsPlaying());
        }
    }
    }

