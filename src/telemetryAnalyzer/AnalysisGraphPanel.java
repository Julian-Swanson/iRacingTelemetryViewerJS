package telemetryAnalyzer;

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

    private Graphics2D g2D;

    private LapInfo lap;
    private IBTVariable ibtVariable;
    private IBTInterface ibtInterface;

    private Timer timer;
    private JPanel mainPanel;
    private JPanel xAxisPanel;
    private JPanel yAxisPanel;

    public AnalysisGraphPanel() {// LapInfo lap, IBTVariable ibtVariable, IBTInterface ibtInterface) {

        this.setSize(500, 500);

        timer = new Timer(50, null);

        yAxisPanel = new JPanel();
        yAxisPanel.setBounds(0, 0, 100, this.getHeight());

        xAxisPanel = new JPanel();
        xAxisPanel.setBounds(100, this.getHeight() - 100, this.getWidth() - 100, 100);

        mainPanel = new JPanel();
        mainPanel.setBounds(100, 0, this.getWidth() - 100, this.getHeight() - 100);
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        this.lap = lap;
        this.ibtVariable = ibtVariable;
        this.ibtInterface = ibtInterface;

        this.setLayout(null);

        this.add(yAxisPanel);
        this.add(xAxisPanel);
        this.add(mainPanel);

        this.setVisible(true);

        // paint(getGraphics());

    }

    public void paint(Graphics g) {

        super.paint(g);

        g2D = (Graphics2D) g;

        xAxisPanel.setBounds(100, this.getHeight() - 100, this.getWidth() - 100, 100);
        mainPanel.setBounds(100, 0, this.getWidth() - 100, this.getHeight() - 100);
        yAxisPanel.setBounds(0, 0, 100, this.getHeight());

        configureXAxisPanel();
        configureYAxisPanel();

    }

    private void configureYAxisPanel() {

        // Magnitude used should be the bigger of the bunch

        // Pretty easy, just get magnitude of variable and divide it amonst how many
        // splits there are

        int height = mainPanel.getHeight();
        int width = 100;
        int splitsAmount = 10;
        int splitOffset = height / splitsAmount;

        for (int i = 0; i < splitOffset; i++) {
            g2D.drawLine(width, height - splitOffset * i, 0, height - splitOffset * i);
        }

    }

    private int getYcoordinateCaluclation(double value) {

        return 0;

    }

    private int getXcoordinateCaluclation(double value) {

        return 0;

    }

    private void configureXAxisPanel() {

        int width = mainPanel.getWidth();
        int spacing = 100;
        int splitOffset = width / 10;
        int splitsAmount = 10;
        int heightOffset = mainPanel.getHeight();
        int height = 100;

        for (int i = 0; i < splitsAmount; i++) {
            g2D.drawLine(spacing + splitOffset * i, heightOffset, spacing + splitOffset * i, heightOffset + height);
        }
        /*
         * 
         * x axis should be constant amongst the variables, however, this gets
         * complicated with which
         * 
         * Similar idea, thought it gets more complicated with overlapping variables.
         * For bar graphs
         * there are two approaches, offset, or, overlap with color change and changing
         * opacity
         * 
         * Histograms are similar
         * 
         * Line graphs can just overlap straight
         * 
         * All graphs however should be somewhat transparent, and should be different
         * colors
         * 
         * something which should be highlighted is differences, for histograms for
         * example, put a number to the differences
         * with line graphs, the area should be calulated between and displayed
         * 
         * Graphs should be able to be zoomed in on changin the text size, or maybe
         * buttons in the areas which allow
         * for a text to show what is the difference.
         * 
         */

    }

    public void xAxisInput() {


    }

    public void yAxisInput() {


    }


    @Override
    public void actionPerformed(ActionEvent e) {

        repaint();

    }
}
