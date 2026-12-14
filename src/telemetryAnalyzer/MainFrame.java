package telemetryAnalyzer;

import java.awt.Graphics;
import java.awt.Graphics2D;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    public MainFrame() {

        this.setTitle("Main Frame");

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);
        mainPanel.add(new ButtonPanel());

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);

        this.add(mainPanel);

        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }


}
