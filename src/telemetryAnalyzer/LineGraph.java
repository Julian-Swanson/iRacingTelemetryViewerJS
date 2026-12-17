package telemetryAnalyzer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Timer;
import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.Lap;


public class LineGraph extends AnalysisGraphPanel {

    LineGraph() {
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

    }

    private void configureMainPanel() {

    }


}
