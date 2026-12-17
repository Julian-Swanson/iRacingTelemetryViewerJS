package telemetryParser;

import java.util.ArrayList;

public class IBTVariableContainer {

    private Lap lap;

    private ArrayList<Integer> xAxis = new ArrayList();

    private int xStart;
    private int xEnd;
    private int totalFrames;

    public IBTVariableContainer(Lap lap) {
        this.lap = lap;
    }

}
