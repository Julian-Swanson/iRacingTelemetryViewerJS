package telemetryAnalyzer;

import java.awt.Graphics;
import java.awt.Graphics2D;

import java.awt.*;

import javax.swing.JFrame;
import javax.swing.JPanel;

import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.LapInfo;

public class AnalysisGraphFrame extends JFrame {

    private LapInfo lap;
    private IBTVariable ibtVariable;
    private IBTInterface ibtInterface;

    public AnalysisGraphFrame(LapInfo lap, IBTVariable ibtVariable, IBTInterface ibtInterface) {

        this.setSize(500, 500);

        JPanel mainPanel = new JPanel();

        this.lap = lap;
        this.ibtVariable = ibtVariable;
        this.ibtInterface = ibtInterface;
        
        paint(getGraphics());

    }

    public void paint(Graphics g) {

        Graphics2D g2D = (Graphics2D) g;

        


    }

}
