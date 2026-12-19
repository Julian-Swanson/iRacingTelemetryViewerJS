package telemetryParser;

import java.util.ArrayList;

/**
 * XYArrayList
 */
public class XYArrayList {

    private ArrayList<Object> xArrayOne;

    private ArrayList<Object> yArrayOne;

    private ArrayList<Object> xArrayTwo;

    private ArrayList<Object> yArrayTwo;

    private IBTVariable variableX;

    private IBTVariable variableY;

    public XYArrayList(ArrayList<Object> xArrayOne, ArrayList<Object> xArrayTwo, ArrayList<Object> yArrayOne,
            ArrayList<Object> yArrayTwo, IBTVariable variableX, IBTVariable variableY) {

        this.xArrayOne = xArrayOne;
        this.xArrayTwo = xArrayTwo;
        this.yArrayOne = yArrayOne;
        this.yArrayTwo = yArrayTwo;

        this.variableX = variableX;
        this.variableY = variableY;

    }

    public ArrayList<Object> getxArrayOne() {
        return xArrayOne;
    }

    public ArrayList<Object> getxArrayTwo() {
        return xArrayTwo;
    }

    public ArrayList<Object> getyArrayOne() {
        return yArrayOne;
    }

    public ArrayList<Object> getyArrayTwo() {
        return yArrayTwo;
    }

    public IBTVariable getVariableX() {
        return variableX;
    }
    
    public IBTVariable getVariableY() {
        return variableY;
    }


}
