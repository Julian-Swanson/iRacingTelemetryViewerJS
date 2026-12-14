package telemetryAnalyzer;

import javax.swing.*;
import java.awt.*;

public class LapsFrame extends JFrame {

    LapsFrame() {

        this.setSize(200, 700);
        this.setTitle("Laps");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);

        


        this.add(mainPanel);

        this.setLocationRelativeTo(null);
        this.setVisible(true);


    }

}
