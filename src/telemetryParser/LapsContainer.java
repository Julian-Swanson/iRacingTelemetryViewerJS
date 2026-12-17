package telemetryParser;

import java.util.ArrayList;
import java.util.HashMap;

public class LapsContainer {

    private ArrayList<LapVariableXY> lapContainerArrayList;

    public LapsContainer() {
        
        lapContainerArrayList = new ArrayList<>();

    }

    public ArrayList<LapVariableXY> getLapContainerArrayList() {
        
        return lapContainerArrayList;
    
    }

    public void addLap(LapVariableXY lapXY) {

        lapContainerArrayList.add(lapXY);

    }

    public void removeLap(LapVariableXY lapXY) {

        lapContainerArrayList.remove(lapXY);

    }


}
