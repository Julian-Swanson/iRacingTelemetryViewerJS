package telemetryParser;

import java.util.ArrayList;

public class LapVariableXY {

    ArrayList<Object> xArrayList;
    ArrayList<Object> yArrayList;

    public LapVariableXY(IBTInterface ibtInterface, LapInfo lap, IBTVariable yAxisVariable, IBTVariable xAxisVariable) {

        xArrayList = new ArrayList<>();
        yArrayList = new ArrayList<>();

        for (int i =  lap.getLapStartFrame(); i <= (int) lap.getLapEndFrame(); i++) {

            xArrayList.add(ibtInterface.getVariableValueAtFrame(i, xAxisVariable));
            yArrayList.add(ibtInterface.getVariableValueAtFrame(i, yAxisVariable));

        }

    }

    public ArrayList<Object> getxArrayList() {
        return xArrayList;
    }

    public ArrayList<Object> getyArrayList() {
        return yArrayList;
    }

}
