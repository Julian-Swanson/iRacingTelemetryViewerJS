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
    private double maxYcoord;
    private double minYcoord;
    private double maxXcoord;
    private double minXcoord;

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

        g2D.setColor(Color.BLACK);

        ArrayList<Lap> laps = MainSource.lapsContainer.getLaps();
        IBTVariable lapDistVar = laps.get(0).getIbtInterface().getIBTVariablesHashMap().get("LapDist");

        double rawYCoordOne;
        double rawYCoordTwo;
        double rawXCoordOne;
        double rawXCoordTwo;

        int mainWidth = mainPanel.getWidth();
        int mainHeight = mainPanel.getHeight();

        addLabelsXAxis();
        addLabelsYAxis();

        g2D.translate(mainPanel.getX(), mainPanel.getY());

        for (Lap lap : laps) {
            
            ArrayList<Object> rawXCoordOneList = new ArrayList<>();
            ArrayList<Object> rawXCoordTwoList = new ArrayList<>();
            ArrayList<Object> rawYCoordOneList = new ArrayList<>();
            ArrayList<Object> rawYCoordTwoList = new ArrayList<>();

            g2D.setColor(lap.getColor());

            for (int i = lap.getLapStartFrame(); i < lap.getLapEndFrame() - 1; i++) {

                rawYCoordOne = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i, variable));
                rawXCoordOne = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i, lapDistVar));
                rawYCoordTwo = ((Float) lap.getIbtInterface().getVariableValueAtFrame(i + 1, variable));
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

                sizeYcoord = maxYcoord - minYcoord;
                sizeXcoord = maxXcoord - minXcoord;

                rawXCoordOneList.add(rawXCoordOne);
                rawXCoordTwoList.add(rawXCoordTwo);
                rawYCoordOneList.add(rawYCoordOne);
                rawYCoordTwoList.add(rawYCoordTwo);

                double framePointOne = ((double) rawXCoordOne / (double) sizeXcoord) * mainWidth;
                double framePointTwo = ((double) rawXCoordTwo / (double) sizeXcoord) * mainWidth;

                double valuePointOne = mainHeight
                        - ((double) (rawYCoordOne - minYcoord) / (double) sizeYcoord) * mainHeight;
                double valuePointTwo = mainHeight
                        - ((double) (rawYCoordTwo - minYcoord) / (double) sizeYcoord) * mainHeight;

                g2D.drawLine((int) framePointOne, (int) valuePointOne, (int) framePointTwo, (int) valuePointTwo);

                // lap.addLapXY(variable, lapDistVar, new XYArrayList(rawXCoordOneList,
                // rawXCoordTwoList, rawYCoordOneList,
                // rawYCoordTwoList, lapDistVar, variable));

            }
            /*
             * g2D.translate(mainPanel.getX(), mainPanel.getY());
             * 
             * for (int i = lap.getLapStartFrame(); i < lap.getLapEndFrame() - 1; i++) {
             * 
             * rawXCoordOne = (Double) rawXCoordOneList.get(i);
             * rawXCoordTwo = (Double) rawXCoordTwoList.get(i);
             * rawYCoordOne = (Double) rawYCoordOneList.get(i);
             * rawYCoordTwo = (Double) rawYCoordTwoList.get(i);
             * 
             * double framePointOne = ((double) rawXCoordOne / (double) sizeXcoord) *
             * mainWidth;
             * double framePointTwo = ((double) (rawXCoordTwo) / (double) sizeXcoord) *
             * mainWidth;
             * 
             * double valuePointOne = mainHeight
             * - ((double) (rawYCoordOne - minYcoord) / (double) sizeYcoord) * mainHeight;
             * double valuePointTwo = mainHeight
             * - ((double) (rawYCoordTwo - minYcoord) / (double) sizeYcoord) * mainHeight;
             * 
             * g2D.drawLine((int) framePointOne, (int) valuePointOne, (int) framePointTwo,
             * (int) valuePointTwo);
             * 
             * }
             */
        }

        /*
         * for (int j = 0; j < rawXCoordOneList.size(); j++) {
         * 
         * rawXCoordOne = (Double) rawXCoordOneList.get(j);
         * rawXCoordTwo = (Double) rawXCoordTwoList.get(j);
         * rawYCoordOne = (Double) rawYCoordOneList.get(j);
         * rawYCoordTwo = (Double) rawYCoordTwoList.get(j);
         * 
         * double framePointOne = ((double) rawXCoordOne / (double) sizeXcoord) *
         * mainWidth;
         * double framePointTwo = ((double) (rawXCoordTwo) / (double) sizeXcoord) *
         * mainWidth;
         * 
         * double valuePointOne = mainHeight
         * - ((double) (rawYCoordOne - minYcoord) / (double) sizeYcoord) * mainHeight;
         * double valuePointTwo = mainHeight
         * - ((double) (rawYCoordTwo - minYcoord) / (double) sizeYcoord) * mainHeight;
         * 
         * g2D.drawLine((int) framePointOne, (int) valuePointOne, (int) framePointTwo,
         * (int) valuePointTwo);
         * 
         * }
         */
    }

    private void addLabelsXAxis() {

        double splitLabelsNum = sizeXcoord / splitsAmountX;

        for (int i = 0; i < splitsAmountX; i++) {
            g2D.drawString(String.format("%.2f %s", splitLabelsNum * i, "m"),
                    (int) Math.round(xPadding + splitOffsetX * i), mainPanelHeight + yPadding / 2);
        }

    }

    private void addLabelsYAxis() {

        xPadding = 70;

        double splitsLabelsNum = sizeYcoord / splitsAmountY;

        double multiplier = 1;

        String variableUnit = variable.getUnit();

        if (variable.getName().equals("Speed")) {
            multiplier = 3.6;
            variableUnit = "km/h";
        }

        for (int i = 0; i <= splitsAmountY; i++) {
            g2D.drawString(String.format("%.2f %s", multiplier * splitsLabelsNum * (splitsAmountY - i), variableUnit),
                    0, (int) Math.round(splitOffsetY * i));
        }

    }

}
