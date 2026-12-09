package telemetryAnalyzer;

import javax.swing.*;
import javax.swing.text.JTextComponent;

import telemetryParser.ibtContainer;
import telemetryParser.ibtInterfacer;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;

public class analysisInterface {

    public static void analysisInterface() {

        JFrame frame = new JFrame("Telemetry Analysis");
        frame.setSize(900, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBorder(null);

        JLabel fileInsertText = new JLabel();
        fileInsertText.setSize(100, 100);
        fileInsertText.setText("INSERT FILE");

        JLabel fileValidityText = new JLabel();
        fileValidityText.setSize(100, 100);
        fileValidityText.setText("no chosen file");

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSize(200, 200);
        fileChooser.addActionListener(e -> {
            File result = fileChooser.getSelectedFile();
            if (fileSelector(result)) {
                fileValidityText.setText("valid");
                fileChooser.setVisible(false);
            } else {
                fileValidityText.setText("invalid");
            }
        });

        JButton fileChooseButton = new JButton();
        fileChooseButton.setSize(200, 200);
        fileChooseButton.setText("File Chooser");
        fileChooseButton.addActionListener(e -> {
            if (fileChooser.isVisible() == false) {
                fileChooser.setVisible(true);
            } else {
                fileChooser.setVisible(false);

            }
        });

        JLabel sessionFiles = new JLabel();
        sessionFiles.setSize(500,200);
        sessionFiles.setText(ibtContainer.getIbtFiles().toString());

        panel.add(fileInsertText);
        panel.add(fileChooser);
        panel.add(fileChooseButton);
        panel.add(fileValidityText);
        panel.add(sessionFiles);
        frame.add(panel);

        frame.setVisible(true);

    }

    public static boolean fileSelector(File file) {

        System.out.println(file);

        if (file.toString().endsWith(".ibt")) {
            ibtContainer.addIbtFile(file);
            return true;
        } else {
            return false;
        }

    }

}
