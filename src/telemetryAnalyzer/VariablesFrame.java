
package telemetryAnalyzer;

import javax.swing.*;

import Main.MainSource;
import telemetryParser.IBTInterface;
import telemetryParser.IBTVariable;
import telemetryParser.Lap;
import telemetryParser.LapsContainer;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class VariablesFrame extends JFrame {

    public VariablesFrame() {

        System.out.println("construct");

        this.setSize(200, 700);
        this.setTitle("Variables");
        this.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);
        
        System.out.println("construct2");

        JPanel mainPanel = new JPanel();
        mainPanel.setSize(500, 500);

        if (MainSource.lapsContainer.getCommonVariables() != null) {

            int variableListSize = MainSource.lapsContainer.getVariablesSize();
            ArrayList<IBTVariable> variableList = MainSource.lapsContainer.getCommonVariables();

            for (int i = 0; i < variableListSize; i++) {

                int variableIndex = i;
                IBTVariable variable = variableList.get(i);

                mainPanel.add(new JButton(
                        String.format("%s", variableList.get(variableIndex).getName())) {
                    {
                        addActionListener(e -> {
                            new AnalysisGraphFrame(variable);
                        });
                    }
                });
            }
        }

        this.add(mainPanel);
        
        System.out.println("construct3");

        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

}
