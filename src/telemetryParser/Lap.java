package telemetryParser;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;

public class Lap {

    private Object lapNum;
    private Object lapTime;
    private Object lapValidity;
    @SuppressWarnings("unused")
    private Object trackTemp;
    @SuppressWarnings("unused")
    private Object airTemp;
    @SuppressWarnings("unused")
    private Object humidity;
    @SuppressWarnings("unused")
    private Object fuel;
    @SuppressWarnings("unused")
    private Object windVelocity;
    @SuppressWarnings("unused")
    private Object windDir;
    @SuppressWarnings("unused")
    private Object precipitation;
    @SuppressWarnings("unused")
    private Object trackWetness;
    private int lapStartFrame;
    private int lapEndFrame;
    private IBTInterface ibtInterface;
    private HashMap<String, XYArrayList> xyVariableHashMap;
    private Color lapColor = Color.BLACK;

    public Lap(Object lapNum,
            Object lapTime,
            Object lapValidity,
            Object trackTemp,
            Object airTemp,
            Object humidity,
            Object fuel,
            Object windVelocity,
            Object windDir,
            Object precipitation,
            Object trackWetness,
            Object lapStartFrame, IBTInterface ibtInterface) {

            this.lapNum = lapNum;
            this.lapTime = lapTime;
            this.lapValidity = lapValidity;
            this.trackTemp = trackTemp;
            this.airTemp = airTemp;
            this.humidity = humidity;
            this.fuel = fuel;
            this.windVelocity = windVelocity;
            this.windDir = windDir;
            this.precipitation = precipitation;
            this.trackWetness = trackWetness;
            this.lapStartFrame = (int) lapStartFrame;
            this.ibtInterface = ibtInterface;

            xyVariableHashMap = new HashMap<>();

    }

    public Object getLapTime() {
        return lapTime;
    }

    public Object getNum() {
        return lapNum;
    }

	public Object getValid() {
        return lapValidity;
    }

    public void setLapEndFrame(Object lapEndFrame) {
        this.lapEndFrame = (int) lapEndFrame;
    }

    public int getLapStartFrame() {
        return (int) lapStartFrame;
    }

    public int getLapEndFrame() {
        return (int) lapEndFrame;
    }

    public int getTotalFrames() {
        return (int) lapEndFrame - (int) lapStartFrame;
    }

    public IBTInterface getIbtInterface() {
        return ibtInterface;
    }

    public void addLapXY(IBTVariable variableX, IBTVariable variableY, XYArrayList xyArrayList) {
       
        String name = (variableX.getName() + variableY.getName());

        xyVariableHashMap.put(name, xyArrayList);
        
    }

    public HashMap<String, XYArrayList> getXyVariableHashMap() {
        return xyVariableHashMap;
    }

    public Color getColor() {

        return lapColor;

    }

    public void setColor(Color lapColor) {

        this.lapColor = lapColor;

    }

    public void setXYArrayLists(ArrayList<Object> rawXCoordOneList, ArrayList<Object> rawXCoordTwoList,
            ArrayList<Object> rawYCoordOneList, ArrayList<Object> rawYCoordTwoList) {
/*
                this.rawXCoordOneList = rawXCoordOneList;
                this.rawXCoordTwoList = rawXCoordTwoList;
                this.rawYCoordOneList = rawYCoordOneList;
                this.rawYCoordTwoList = rawYCoordTwoList;
 */
            }

}
