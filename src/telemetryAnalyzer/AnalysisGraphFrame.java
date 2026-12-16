package telemetryAnalyzer;

import javax.swing.JFrame;

public class AnalysisGraphFrame extends JFrame {

    AnalysisGraphPanel panel;

    public AnalysisGraphFrame() {

        panel = new AnalysisGraphPanel();

        this.setSize(500,500);
        this.add(panel);
        
        this.setVisible(true);

    }

    private void configureMainPanel() {

        


    }

}
