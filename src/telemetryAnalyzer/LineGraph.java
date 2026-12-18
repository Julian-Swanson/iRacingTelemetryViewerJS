package telemetryAnalyzer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Timer;

import Main.MainSource;

import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.Lap;

public class LineGraph extends AnalysisGraphPanel {

    private IBTVariable variable;
    private ArrayList<Lap> laps = new ArrayList<>();

    LineGraph(IBTVariable variable) {
        this.variable = variable;
    }

    @Override
    public void paint(Graphics g) {

        super.paint(g);

        g2D = (Graphics2D) g;

        xAxisPanel.setBounds(100, this.getHeight() - 100, this.getWidth() - 100, 100);
        mainPanel.setBounds(100, 0, this.getWidth() - 100, this.getHeight() - 100);
        yAxisPanel.setBounds(0, 0, 100, this.getHeight());

        configureXAxisPanel();
        configureYAxisPanel();
        configureMainPanel();

    }

    private void configureMainPanel() {

        ArrayList<Lap> laps = MainSource.lapsContainer.getLaps();
        IBTVariable lapDistVar = laps.get(0).getIbtInterface().getIBTVariablesHashMap().get("LapDist");

        int maxYcoord = 0;
        int minYcoord = 0;

        int rawYCoordOne;
        int rawYCoordTwo;
        int rawXCoordOne;
        int rawXCoordTwo;

        int mainWidth = mainPanel.getWidth();
        int mainHeight = mainPanel.getHeight();

        ArrayList<Integer> rawXCoordOneList = new ArrayList<>();
        ArrayList<Integer> rawXCoordTwoList = new ArrayList<>();
        ArrayList<Integer> rawYCoordOneList = new ArrayList<>();
        ArrayList<Integer> rawYCoordTwoList = new ArrayList<>();
        
        g2D.translate(mainPanel.getX(), mainPanel.getY());

        for (Lap lap : laps) {
            for (int i = lap.getLapStartFrame(); i < lap.getLapEndFrame(); i++) {
                rawYCoordOne = Math.round((Float) lap.getIbtInterface().getVariableValueAtFrame(i, variable));
                rawYCoordTwo = Math.round((Float) lap.getIbtInterface().getVariableValueAtFrame(i+1, variable));

                if (rawYCoordTwo > maxYcoord) {
                    maxYcoord = rawYCoordTwo;
                }

                if (minYcoord > rawYCoordTwo) {
                    minYcoord = rawYCoordTwo;
                }

                rawXCoordOne = Math.round((Float) lap.getIbtInterface().getVariableValueAtFrame(i, lapDistVar));
                rawXCoordTwo = Math.round((Float) lap.getIbtInterface().getVariableValueAtFrame(i+1, lapDistVar));

                rawXCoordOneList.add(rawXCoordOne);
                rawXCoordTwoList.add(rawXCoordTwo);
                rawYCoordOneList.add(rawYCoordOne);
                rawYCoordTwoList.add(rawYCoordTwo);
            }

            int sizeYcoord = maxYcoord - minYcoord;

            for (int j = 0; j < lap.getLapEndFrame() - lap.getLapStartFrame(); j++) {


                rawXCoordOne = rawXCoordOneList.get(j);
                rawXCoordTwo = rawXCoordTwoList.get(j);
                rawYCoordOne = rawYCoordOneList.get(j);
                rawYCoordTwo = rawYCoordTwoList.get(j);

                int totalFrames = lap.getLapEndFrame() - lap.getLapStartFrame();
                
                double framePointOne = ((double)j/(double)totalFrames)*mainWidth;
                double framePointTwo = ((double)(j+1)/(double)totalFrames)*mainWidth;
                double valuePointOne = mainHeight - ((double)rawYCoordOne/(double)sizeYcoord)*mainHeight;
                double valuePointTwo = mainHeight - ((double)rawYCoordTwo/(double)sizeYcoord)*mainHeight;

                g2D.drawLine((int) framePointOne, (int) valuePointOne, (int) framePointTwo, (int) valuePointTwo);

            }

        }
    }

}
