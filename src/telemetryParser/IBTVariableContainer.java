package telemetryParser;

import java.util.ArrayList;

public class IBTVariableContainer {

    private LapInfo lap;

    private ArrayList<Integer> xAxis = new ArrayList();

    private int xStart;
    private int xEnd;
    private int totalFrames;

    public IBTVariableContainer(LapInfo lap) {
        this.lap = lap;
    }

}
