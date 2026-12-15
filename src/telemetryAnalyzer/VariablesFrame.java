
package telemetryAnalyzer;

import javax.swing.*;

import Main.MainSource;
import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.LapInfo;

import java.awt.*;
import java.io.File;

public class VariablesFrame extends JFrame {

    private File file = null;
    private LapInfo lap;
    private IBTInterface ibtInterface;

    VariablesFrame(File file, LapInfo lap) {

        this.file = file;
        this.lap = lap;
        this.ibtInterface = MainSource.ibtContainer.getIBTInterface(file);

        this.setSize(200, 700);
        this.setTitle("Laps");
        this.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);

        for (int i = 0; i < MainSource.ibtContainer.getIbtVariablesArrayList(file).size(); i++) {

            int variableIndex = i;
            IBTVariable variable = MainSource.ibtContainer.getIbtVariablesArrayList(file).get(i);

            mainPanel.add(new JButton(
                    String.format("%s", MainSource.ibtContainer.getIbtVariablesArrayList(file).get(i).getName())) {
                {
                    addActionListener(e -> {
                        //new AnalysisGraphFrame(lap, variable, ibtInterface);
                    });
                }
            });
        }

        this.add(mainPanel);

        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

}
