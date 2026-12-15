package telemetryAnalyzer;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.LapInfo;

public class AnalysisGraphPanel extends JPanel implements ActionListener {

    private LapInfo lap;
    private IBTVariable ibtVariable;
    private IBTInterface ibtInterface;

    private Timer timer;
    private JPanel mainPanel;
    private JPanel xAxisPanel;
    private JPanel yAxisPanel;

    public AnalysisGraphPanel() {//LapInfo lap, IBTVariable ibtVariable, IBTInterface ibtInterface) {

        this.setSize(500, 500);

        timer = new Timer(50, null);

        yAxisPanel = new JPanel();
        yAxisPanel.setBackground(Color.BLUE);
        yAxisPanel.setBounds(0, 0, 100, this.getHeight());

        xAxisPanel = new JPanel();
        xAxisPanel.setBackground(Color.BLACK);
        xAxisPanel.setBounds(100, this.getHeight()-100, this.getWidth()-100, 100);

        mainPanel = new JPanel();
        mainPanel.setBounds(100, 0, this.getWidth()-100, this.getHeight()-100);

        this.lap = lap;
        this.ibtVariable = ibtVariable;
        this.ibtInterface = ibtInterface;

        this.setLayout(null);

        this.add(yAxisPanel);
        this.add(xAxisPanel);
        this.add(mainPanel);

        this.setVisible(true);
        
        //paint(getGraphics());

    }

    public void paint(Graphics g) {

        super.paint(g);
        
        Graphics2D g2D = (Graphics2D) g;

        xAxisPanel.setBounds(100, this.getHeight()-100, this.getWidth()-100, 100);
        mainPanel.setBounds(100, 0, this.getWidth()-100, this.getHeight()-100);
        yAxisPanel.setBounds(0, 0, 100, this.getHeight());

        configureXAxisPanel(g2D); 
        configureYAxisPanel(g2D); 
        configureMainPanel(g2D);

    }

    private void configureMainPanel(Graphics2D g2d) {
    


    }

    private void configureYAxisPanel(Graphics2D g2d) {
    
        int height = mainPanel.getHeight();
        int width = 100;

        int splitOffset = height/10;

        for (int i = 0; i < 10; i++) {
            g2d.drawLine(100, splitOffset*i, 0, splitOffset*i);
        }


    }

    private void configureXAxisPanel(Graphics2D g2d) {



    }

    @Override
    public void actionPerformed(ActionEvent e) {

        repaint();

    }
}
