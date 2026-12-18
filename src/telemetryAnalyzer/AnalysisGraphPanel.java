package telemetryAnalyzer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import telemetryParser.IBTVariable;

public class AnalysisGraphPanel extends JPanel implements ActionListener {

    protected Graphics2D g2D;

    protected JPanel mainPanel;
    protected JPanel xAxisPanel;
    protected JPanel yAxisPanel;
    protected int splitsAmountY;
    protected int splitsAmountX;
    protected double splitOffsetY;
    protected double splitOffsetX;
    protected int xPadding;
    protected int yPadding;

    protected int mainPanelWidth;

    protected int mainPanelHeight;


    AnalysisGraphPanel(int padding, IBTVariable variable) {//LapInfo lap, IBTVariable ibtVariable, IBTInterface ibtInterface) {
        
        this.setSize(500, 500);

        new Timer(50, null);
        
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
        this(100, null);
    }

    public void paint(Graphics g) {

        super.paint(g);

        g2D = (Graphics2D) g;

        xAxisPanel.setBounds(xPadding, this.getHeight() - yPadding, this.getWidth() - xPadding, yPadding);
        mainPanel.setBounds(xPadding, 0, this.getWidth() - xPadding, this.getHeight() - yPadding);
        yAxisPanel.setBounds(0, 0, xPadding, this.getHeight());

        mainPanelWidth = mainPanel.getWidth();
        mainPanelHeight = mainPanel.getHeight();

        configureXAxisPanel();
        configureYAxisPanel();

    }

    protected void configureYAxisPanel() {

        // Magnitude used should be the bigger of the bunch

        // Pretty easy, just get magnitude of variable and divide it amonst how many
        // splits there are
;
        splitsAmountY = 10;
        splitOffsetY = mainPanelHeight / splitsAmountY;

        for (int i = 0; i < splitsAmountY; i++) {
            g2D.drawLine(xPadding, (int) Math.round(mainPanelHeight - splitOffsetY * i), 0, (int) Math.round((mainPanelHeight - splitOffsetY * i)));
        }

    }

    protected void configureXAxisPanel() {

        splitsAmountX = 10;
        splitOffsetX = mainPanelWidth / 10;

        for (int i = 0; i < splitsAmountX; i++) {
            g2D.drawLine((int) (xPadding + splitOffsetX * i), mainPanelHeight, (int) (xPadding + splitOffsetX * i), mainPanelHeight + yPadding);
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
