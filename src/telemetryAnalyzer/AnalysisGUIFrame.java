package telemetryAnalyzer;

import java.awt.Graphics;
import java.awt.Graphics2D;

import java.awt.*;
import javax.swing.JFrame;

public class AnalysisGUIFrame extends JFrame {

    AnalysisGraphPanel panel;

    public AnalysisGUIFrame(){

        panel = new AnalysisGraphPanel();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);

        this.add(panel);
        this.pack();

        this.setLocationRelativeTo(null);
        this.setVisible(true);

        FileSelectorFrame fileSelector = new FileSelectorFrame();

    }


}
