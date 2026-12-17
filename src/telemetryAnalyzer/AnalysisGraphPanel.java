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

    protected Graphics2D g2D;

    private Timer timer;
    protected JPanel mainPanel;
    protected JPanel xAxisPanel;
    protected JPanel yAxisPanel;
    protected int xPadding;
    protected int yPadding;

    private LapInfo lap;
    private IBTVariable ibtVariable;
    private IBTInterface ibtInterface;

    AnalysisGraphPanel(int padding) {//LapInfo lap, IBTVariable ibtVariable, IBTInterface ibtInterface) {
        
        this.lap = lap;
        this.ibtVariable = ibtVariable;
        this.ibtInterface = ibtInterface;

        this.setSize(500, 500);

        timer = new Timer(50, null);
        
        this.xPadding = padding;
        this.yPadding = padding;

        yAxisPanel = new JPanel();
        yAxisPanel.setBounds(0, 0, padding, this.getHeight());

        xAxisPanel = new JPanel();
        xAxisPanel.setBounds(padding, this.getHeight() - padding, this.getWidth() - padding, padding);

        mainPanel = new JPanel();
        mainPanel.setBounds(padding, 0, this.getWidth() - padding, this.getHeight() - padding);
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        this.setLayout(null);

        this.add(yAxisPanel);
        this.add(xAxisPanel);
        this.add(mainPanel);

        this.setVisible(true);

    }

    AnalysisGraphPanel() {
        this(100);
    }

    public void paint(Graphics g) {

        super.paint(g);

        g2D = (Graphics2D) g;

        xAxisPanel.setBounds(xPadding, this.getHeight() - yPadding, this.getWidth() - xPadding, yPadding);
        mainPanel.setBounds(xPadding, 0, this.getWidth() - xPadding, this.getHeight() - yPadding);
        yAxisPanel.setBounds(0, 0, xPadding, this.getHeight());

        configureXAxisPanel();
        configureYAxisPanel();

    }

    protected void configureYAxisPanel() {

        // Magnitude used should be the bigger of the bunch

        // Pretty easy, just get magnitude of variable and divide it amonst how many
        // splits there are

        int height = mainPanel.getHeight();
        int width = this.getWidth() - mainPanel.getWidth();
        int splitsAmount = 10;
        int splitOffset = height / splitsAmount;

        for (int i = 0; i < splitOffset; i++) {
            g2D.drawLine(width, height - splitOffset * i, 0, height - splitOffset * i);
        }

    }

    protected void configureXAxisPanel() {

        int width = mainPanel.getWidth();
        int spacing = this.getWidth() - width;
        int splitOffset = width / 10;
        int splitsAmount = 10;
        int heightOffset = mainPanel.getHeight();
        int height = this.getHeight() - heightOffset;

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

    @Override
    public void actionPerformed(ActionEvent e) {

        repaint();

    }
}
