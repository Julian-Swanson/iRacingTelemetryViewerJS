package telemetryAnalyzer;

import javax.swing.*;
import javax.swing.text.JTextComponent;

import telemetryParser.ibtContainer;
import telemetryParser.IBTInterface;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;

public class IBTFileSelector {

    private static int ibtInterfaceIndex = 0;
    private static ArrayList<IBTInterface> ibtInterfacesList = new ArrayList<IBTInterface>();
    
    public static void IBTFileSelector() {

        //frame

        JFrame frame = new JFrame("Telemetry Analysis");
        frame.setSize(900, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //example panel

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 200, 900);
        panel.setBackground(Color.BLUE);

        //File Selector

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
                ibtInterfacesList.add(new telemetryParser.IBTInterface(result, ibtInterfaceIndex));
                ++ibtInterfaceIndex;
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

        if (file.toString().endsWith(".ibt")) {
            return true;
        } else {
            return false;
        }

    }

}
