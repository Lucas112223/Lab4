import java.util.ArrayList;
import java.util.List;

public class LiveRadioPlayer extends  MediaPlayer{

    private List<Station> stationList;
    private Station currentStation;

    public LiveRadioPlayer() {
        super();
        this.stationList = new ArrayList<>();
        this.currentStation = null;
    }

    public List<Station> getStationList() {
        return stationList;
    }

    public void setStationList(List<Station> stationList) {
        this.stationList = stationList;
        if (!stationList.isEmpty()) {
            this.currentStation = stationList.get(0);
        }
    }

    public Station getCurrentStation() {
        return currentStation;
    }

    public void setCurrentStation(Station currentStation) {
        this.currentStation = currentStation;
    }

    public void nextStation() {
        if (stationList.isEmpty()) return;
        int index = stationList.indexOf(currentStation);
        currentStation = stationList.get((index + 1) % stationList.size());
    }

    public void previousStation() {
        if (stationList.isEmpty()) return;
        int index = stationList.indexOf(currentStation);
        currentStation = stationList.get((index - 1 + stationList.size()) % stationList.size());
    }

    @Override
    public String whatsPlaying() {
            return "Live Radio Player: " + currentStation.getFrequency() + ": " + currentStation.getName();

    }
}
