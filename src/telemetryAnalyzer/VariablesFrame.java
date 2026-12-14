
package telemetryAnalyzer;

import javax.swing.*;

import Main.MainSource;
import telemetryParser.LapInfo;

import java.awt.*;
import java.io.File;

public class VariablesFrame extends JFrame {

    private File file = null;

    VariablesFrame(File file) {

        this.file = file;

        this.setSize(200, 700);
        this.setTitle("Laps");
        this.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);

        for (int i = 0; i < MainSource.ibtContainer.getIbtVariablesArrayList(file).size(); i++) {
            int variableIndex = i;

            mainPanel.add(new JButton(String.format("%s", MainSource.ibtContainer.getIbtVariablesArrayList(file).get(i).getName())) {
                {
                    addActionListener(e -> {
                        /*
                        System.out.println(e);

                        file = MainSource.ibtContainer.getIBTFile(fileNumber);
                        for (int j = 0; j < MainSource.ibtContainer.getIBTInterface(file).getLaps().size(); j++) {
                            LapInfo currentLapSelected = MainSource.ibtContainer.getIBTInterface(file).getLaps().get(j);
                            mainPanel.add(
                                    new JButton(String.format(
                                            "Lap: %s Time: %s Valid: %s Lap Start Frame: %s Lap End Frame: %s",
                                            currentLapSelected.getNum(),
                                            currentLapSelected.getLapTime(), currentLapSelected.getValid(),
                                            currentLapSelected.getLapStartFrame(),
                                            currentLapSelected.getLapEndFrame())));
                        
                        }
                    */} 
                   );
                }
            });
        }

        this.add(mainPanel);

        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

}
