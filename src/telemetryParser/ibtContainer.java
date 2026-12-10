package telemetryParser;

import java.io.File;
import java.util.ArrayList;

/*

The purpose of this class is to store the variables and frames for each of the files. This will be done through the IBT interface, and with the containers,
we can store data which can be turned in to graphs. The data should only be present however when necessary, if data exists without a graph, or a purpose, it should
be erased.

*/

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
