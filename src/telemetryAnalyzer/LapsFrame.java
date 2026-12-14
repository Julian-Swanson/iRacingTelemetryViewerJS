package telemetryAnalyzer;

import javax.swing.*;

import Main.MainSource;
import telemetryParser.LapInfo;

import java.awt.*;
import java.io.File;

public class LapsFrame extends JFrame {

    private File file = null;

    LapsFrame() {

        this.setSize(200, 700);
        this.setTitle("Laps");
        this.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);

        for (int i = 0; i < MainSource.ibtContainer.getIBTFiles().size(); i++) {
            int fileNumber = i;

            mainPanel.add(new JButton(String.format("%s", MainSource.ibtContainer.getIBTFile(i).getPath())) {
                {
                    addActionListener(e -> {
                        
                        System.out.println(e);

                        file = MainSource.ibtContainer.getIBTFile(fileNumber);
                        for (int j = 0; j < MainSource.ibtContainer.getIBTInterface(file).getLaps().size(); j++) {
                            LapInfo currentLapSelected = MainSource.ibtContainer.getIBTInterface(file).getLaps().get(j);
                            mainPanel.add(
                                    new JButton(String.format("Lap: %s Time: %s Valid: %s Lap Start Frame: %s Lap End Frame: %s", currentLapSelected.getNum(),
                                            currentLapSelected.getLapTime(), currentLapSelected.getValid(), currentLapSelected.getLapStartFrame(), currentLapSelected.getLapEndFrame())) {
                                                {
                                                    addActionListener(e -> {
                                                        new VariablesFrame(file, currentLapSelected);
                                                    });
                                                }
                                            });
                        }
                    });
                }
            });
        }

        this.add(mainPanel);

        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

}
