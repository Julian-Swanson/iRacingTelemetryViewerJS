package telemetryAnalyzer;

import javax.swing.*;
import javax.swing.text.JTextComponent;

import telemetryParser.ibtContainer;
import telemetryParser.IBTInterface;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;

public class FileSelectorFrame extends JFrame {

    private static int ibtInterfaceIndex = 0;
    private static ArrayList<IBTInterface> ibtInterfacesList = new ArrayList<IBTInterface>();
    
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //example panel

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder());

        JPanel fileChooserPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        fileChooserPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        fileChooserPanel.setSize(getPreferredSize());

        JPanel fileChooserButtonPanel = new JPanel(new GridLayout(2, 2));
        fileChooserButtonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JLabel fileInsertText = new JLabel();
        fileInsertText.setText("INSERT FILE");

        JLabel fileValidityText = new JLabel();
        fileValidityText.setText("no chosen file");

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.addActionListener(e -> {
            File result = fileChooser.getSelectedFile();
            if (fileSelector(result)) {
                ibtInterfacesList.add(new telemetryParser.IBTInterface(result, ibtInterfaceIndex));
                ++ibtInterfaceIndex;
                fileValidityText.setText("valid");
                fileChooser.setVisible(false);
                fileInsertText.setVisible(false);
            } else {
                fileValidityText.setText("invalid");
            }
        });

        fileChooserPanel.add(fileInsertText);
        fileChooserPanel.add(fileChooser);
        fileChooserPanel.add(fileValidityText);

        JButton fileChooseButton = new JButton();
        fileChooseButton.setText("File Chooser");
        fileChooseButton.addActionListener(e -> {
            if (fileChooser.isVisible() == false) {
                fileChooser.setVisible(true);
                fileInsertText.setVisible(true);
            } else {
                fileChooser.setVisible(false);
                fileInsertText.setVisible(false);
            }
        });

        fileChooserPanel.add(fileChooseButton);

        JLabel sessionFiles = new JLabel();
        sessionFiles.setSize(500,200);
        sessionFiles.setText(ibtContainer.getIbtFiles().toString());

        mainPanel.add(fileChooserPanel);

        frame.add(mainPanel, BorderLayout.EAST);
        frame.pack();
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
