package telemetryAnalyzer;

import javax.swing.JFrame;

import telemetryParser.IBTVariable;
import telemetryParser.LapsContainer;

public class AnalysisGraphFrame extends JFrame {

    AnalysisGraphPanel panel;

    public AnalysisGraphFrame(IBTVariable variable) {

        panel = new AnalysisGraphPanel(50);//new LineGraph();
        LineGraph lineGraphPanel = new LineGraph(variable);


        this.setSize(500,500);
        this.add(lineGraphPanel);
        
        this.setVisible(true);

    }

    private void configureMainPanel() {

        


    }

}
