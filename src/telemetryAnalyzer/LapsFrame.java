package telemetryAnalyzer;

import javax.swing.*;

import Main.MainSource;
import telemetryParser.Lap;
import telemetryParser.Lap;
import telemetryParser.LapsContainer;

import java.awt.*;
import java.io.File;

public class LapsFrame extends JFrame {

    private File file = null;

    LapsFrame() {

        this.setSize(700, 700);
        this.setTitle("Laps");
        this.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(700, 700);
        mainPanel.setLayout(new GridLayout(0, 1));

        for (int i = 0; i < MainSource.ibtContainer.getIBTFiles().size(); i++) {
            int fileNumber = i;

            mainPanel.add(new JButton(String.format("%s", MainSource.ibtContainer.getIBTFile(i).getPath())) {
                {
                    addActionListener(e -> {

                        mainPanel.updateUI();

                        file = MainSource.ibtContainer.getIBTFile(fileNumber);
                        for (int j = 0; j < MainSource.ibtContainer.getIBTInterface(file).getLaps().size(); j++) {
                            Lap currentLapSelected = MainSource.ibtContainer.getIBTInterface(file).getLaps().get(j);
                            mainPanel.add(
                                    new JCheckBox(String.format(
                                            "Lap: %s Time: %s Valid: %s Lap Start Frame: %s Lap End Frame: %s",
                                            currentLapSelected.getNum(),
                                            currentLapSelected.getLapTime(), currentLapSelected.getValid(),
                                            currentLapSelected.getLapStartFrame(),
                                            currentLapSelected.getLapEndFrame())) {
                                        {
                                            addActionListener(e -> {

                                                if (isSelected()) {
                                                    if (true != MainSource.lapsContainer.getLaps()
                                                            .contains(currentLapSelected)) {
                                                        MainSource.lapsContainer.addLap(currentLapSelected);
                                                    }
                                                } else {
                                                    MainSource.lapsContainer.removeLap(currentLapSelected);
                                                }
                                            });
                                        }
                                    });
                        }
                    });
                }
            });
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        this.add(scrollPane);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

}
