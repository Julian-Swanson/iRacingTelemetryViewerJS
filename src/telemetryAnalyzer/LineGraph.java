package telemetryAnalyzer;

import java.util.ArrayList;

import Main.MainSource;

import java.awt.*;

import telemetryParser.IBTVariable;
import telemetryParser.Lap;

public class LineGraph extends AnalysisGraphPanel {

    private IBTVariable variable;
    private double sizeYcoord;
    private double sizeXcoord;

    LineGraph(IBTVariable variable) {
        this.variable = variable;
        xPadding = 20;
        yPadding = 20;
    }

    @Override
    public void paint(Graphics g) {

        super.paint(g);

        g2D = (Graphics2D) g;

        xAxisPanel.setBounds(xPadding, this.getHeight() - yPadding, this.getWidth() - xPadding, yPadding);
        mainPanel.setBounds(xPadding, 0, this.getWidth() - xPadding, this.getHeight() - yPadding);
        yAxisPanel.setBounds(0, 0, xPadding, this.getHeight());

        configureXAxisPanel();
        configureYAxisPanel();
        configureMainPanel();

    }

    private void configureMainPanel() {

        ArrayList<Lap> laps = MainSource.lapsContainer.getLaps();
        IBTVariable lapDistVar = laps.get(0).getIbtInterface().getIBTVariablesHashMap().get("LapDist");

        double maxYcoord = 0;
        double minYcoord = 0;

        double maxXcoord = 0;
        double minXcoord = 0;

        double rawYCoordOne;
        double rawYCoordTwo;
        double rawXCoordOne;
        double rawXCoordTwo;

        int mainWidth = mainPanel.getWidth();
        int mainHeight = mainPanel.getHeight();

        ArrayList<Double> rawXCoordOneList = new ArrayList<>();
        ArrayList<Double> rawXCoordTwoList = new ArrayList<>();
        ArrayList<Double> rawYCoordOneList = new ArrayList<>();
        ArrayList<Double> rawYCoordTwoList = new ArrayList<>();

        for (Lap lap : laps) {
            for (int i = lap.getLapStartFrame(); i < lap.getLapEndFrame() - 1; i++) {

                rawYCoordOne = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i, variable));
                rawYCoordTwo = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i + 1, variable));
                rawXCoordOne = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i, lapDistVar));
                rawXCoordTwo = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i + 1, lapDistVar));

                if (rawYCoordTwo > maxYcoord) {
                    maxYcoord = rawYCoordTwo;
                }

                if (minYcoord > rawYCoordTwo) {
                    minYcoord = rawYCoordTwo;
                }

                if (rawXCoordTwo > maxXcoord) {
                    maxXcoord = rawXCoordTwo;
                }

                if (rawXCoordTwo < minXcoord) {
                    minXcoord = rawXCoordTwo;
                }

                rawXCoordOneList.add(rawXCoordOne);
                rawXCoordTwoList.add(rawXCoordTwo);
                rawYCoordOneList.add(rawYCoordOne);
                rawYCoordTwoList.add(rawYCoordTwo);
            }

        }

        sizeYcoord = maxYcoord - minYcoord;
        sizeXcoord = maxXcoord - minXcoord;

        addLabelsXAxis();
        addLabelsYAxis();

        g2D.translate(mainPanel.getX(), mainPanel.getY());

        for (int j = 0; j < rawXCoordOneList.size(); j++) {

            rawXCoordOne = rawXCoordOneList.get(j);
            rawXCoordTwo = rawXCoordTwoList.get(j);
            rawYCoordOne = rawYCoordOneList.get(j);
            rawYCoordTwo = rawYCoordTwoList.get(j);

            double framePointOne = ((double) rawXCoordOne / (double) sizeXcoord) * mainWidth;
            double framePointTwo = ((double) (rawXCoordTwo) / (double) sizeXcoord) * mainWidth;
            
            double valuePointOne = mainHeight
                    - ((double) (rawYCoordOne - minYcoord) / (double) sizeYcoord) * mainHeight;
            double valuePointTwo = mainHeight
                    - ((double) (rawYCoordTwo - minYcoord) / (double) sizeYcoord) * mainHeight;

            g2D.drawLine((int) framePointOne, (int) valuePointOne, (int) framePointTwo, (int) valuePointTwo);

        }

    }

    private void addLabelsXAxis() {

        double splitLabelsNum = sizeXcoord/splitsAmountX;

        for (int i = 0; i < splitsAmountX; i++) {
            g2D.drawString(String.format("%.2f %s", splitLabelsNum*i, "m"), (int) Math.round(xPadding + splitOffsetX * i), mainPanelHeight + yPadding/2 );
        }

    }

    private void addLabelsYAxis() {

        xPadding = 70;

        double splitsLabelsNum = sizeYcoord/splitsAmountY;

        double multiplier = 1;

        String variableUnit = variable.getUnit();

        if (variable.getName().equals("Speed")) {
            multiplier = 3.6;
            variableUnit = "km/h";
        }

        for (int i = 0; i <= splitsAmountY; i++) {
            g2D.drawString(String.format("%.2f %s", multiplier*splitsLabelsNum*(splitsAmountY-i), variableUnit), 0, (int) Math.round(splitOffsetY*i));
        }

    }

}
