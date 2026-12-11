package telemetryParser;

public class ibtVariable {

    private String name;
    private String description;
    private int type;
    private String unit;
    private int offsetFrame;
    private int elementCount;
    private int countRepTime;


    public ibtVariable(String name, String description, int type, String unit, int offsetFrame, int elementCount, int countRepTime) {

        this.name = name;
        this.description = description;
        this.type = type;
        this.unit = unit;
        this.offsetFrame = offsetFrame;
        this.elementCount = elementCount;
        this.countRepTime = countRepTime;

    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getType() {
        return type;
    }

    public String getUnit() {
        return unit;
    }

    public int getOffsetFrame() {
        return offsetFrame;
    }

    public int getElementCount() {
        return elementCount;
    }

}
