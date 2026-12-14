package telemetryAnalyzer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class ButtonPanel extends JPanel {

    public ButtonPanel() {

        this.setSize(500, 500);

        JButton selectIBTFiles = new JButton("Select IBT Files");
        selectIBTFiles.addActionListener(e -> {
            FileSelectorFrame fileSelectorFrame = new FileSelectorFrame();
        });

        JButton selectLaps = new JButton("Select Laps");
        selectLaps.addActionListener(e -> selectLapsButtonPressed());

        JButton selectVariables = new JButton("Select Variables");
        selectVariables.addActionListener(e -> selectVariablesButtonPressed());

        this.add(selectIBTFiles);
        this.add(selectLaps);
        this.add(selectVariables);

    }

    private void selectLapsButtonPressed() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectLapsButtonPressed'");
    }

    private void selectVariablesButtonPressed() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectVariablesButtonPressed'");
    }

}
