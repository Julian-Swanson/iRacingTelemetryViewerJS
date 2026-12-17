package telemetryParser;

public class LapInfo {

    private Object lapNum;
    private Object lapTime;
    private Object lapValidity;
    private Object trackTemp;
    private Object airTemp;
    private Object humidity;
    private Object fuel;
    private Object windVelocity;
    private Object windDir;
    private Object precipitation;
    private Object trackWetness;
    private int lapStartFrame;
    private int lapEndFrame;

    public LapInfo(Object lapNum,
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
            Object lapStartFrame) {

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

}
