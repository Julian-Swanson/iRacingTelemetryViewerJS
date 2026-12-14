package telemetryParser;

import java.io.File;
import java.util.HashMap;


public class IBTContainer {

    HashMap<File, File> ibtFiles;
    HashMap<File, IBTInterface> ibtInterfaces;

    private static int index = 0;

    public IBTContainer() {
        
        ibtFiles = new HashMap<>();
        ibtInterfaces = new HashMap<>();

    }    

    public HashMap<File, File> getIBTFiles() {

        return ibtFiles;
        
    }

    public File getIBTFile(File file) {

        return ibtFiles.get(file);

    }

    public void addIBTFile(File file) {

        ibtFiles.put(file, file);
        ibtInterfaces.put(file, new IBTInterface(file));
        ++index;

    }

    public void removeIBTFile(File file) {

        ibtFiles.remove(file);

    }

    public IBTInterface getIBTInterface(File file) {

        return ibtInterfaces.get(file);

    }

}
