package telemetryAnalyzer;

import javax.swing.*;
import javax.swing.text.JTextComponent;

import telemetryParser.IBTContainer;
import telemetryParser.IBTInterface;
import Main.MainSource;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;

public class FileSelectorFrame extends JFrame {

    private static ArrayList<IBTInterface> ibtInterfacesList = new ArrayList<IBTInterface>();
    IBTContainer ibtContainer;

    public FileSelectorFrame() {

        try {
            // Option A: Built-in modern theme (Nimbus)
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");

            // Option B: Match the user's Operating System (Windows, macOS, GTK+)
            // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        //frame

        JFrame frame = new JFrame("Telemetry Analysis");
        frame.setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);

        JPanel fileChooserPanel = new JPanel(new GridLayout(1, 2));
        fileChooserPanel.setBorder(BorderFactory.createLineBorder(Color.black));

        JPanel fileChooserButtonPanel = new JPanel(new GridLayout(4, 1));
        fileChooserButtonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JLabel fileInsertText = new JLabel();
        fileInsertText.setText("INSERT FILE");
        fileInsertText.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel fileValidityText = new JLabel();
        fileValidityText.setText("no chosen file");
        fileValidityText.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel filesChosen = new JLabel("Files Chosen:");
        filesChosen.setHorizontalAlignment(SwingConstants.CENTER);

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.addActionListener(e -> {
            File result = fileChooser.getSelectedFile();
            if (fileSelector(result)) {
                ibtInterfacesList.add(new telemetryParser.IBTInterface(result));
                fileValidityText.setText("valid");
                filesChosen.setText("<html><body style='width: 100%'> Files Chosen: " + MainSource.ibtContainer.getIBTFiles().toString());
            } else {
                fileValidityText.setText("invalid");
            }
        });
                                                                                                                                                                                     

        fileChooserButtonPanel.add(fileInsertText);
        fileChooserPanel.add(fileChooser);
        fileChooserButtonPanel.add(fileValidityText);
        fileChooserButtonPanel.add(filesChosen);
        fileChooserPanel.add(fileChooserButtonPanel);

        frame.add(fileChooserPanel);
        frame.pack();
        frame.setVisible(true);

    }

    public static boolean fileSelector(File file) {

        if (file.toString().endsWith(".ibt") && MainSource.ibtContainer.getIBTFiles().contains(file) != true) {
            MainSource.ibtContainer.addIBTFile(file);
            return true;
        } else {
            return false;
        }

    }

}
