package telemetryParser;

import java.io.File;
import java.util.ArrayList;

public class ibtContainer {

    public static ArrayList<File> ibtFiles = new ArrayList<>();

    public static void addIbtFile(File file) {

        if (ibtFiles.contains(file)) {
            System.out.println("already added");
            System.out.println(ibtFiles.toString());
        } else {
            ibtFiles.add(file);
            System.out.println(ibtFiles.toString());
        }
    
    }

    public static ArrayList<File> getIbtFiles() {
        return ibtFiles;
    }



}
