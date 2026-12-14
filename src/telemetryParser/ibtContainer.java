package telemetryParser;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;


public class IBTContainer {

    ArrayList<File> ibtFiles;
    HashMap<File, IBTInterface> ibtInterfaces;

    private static int index = 0;

    public IBTContainer() {
        
        ibtFiles = new ArrayList<>();
        ibtInterfaces = new HashMap<>();

    }    

    public ArrayList<File> getIBTFiles() {

        return ibtFiles;
        
    }

    public File getIBTFile(int index) {

        return ibtFiles.get(index);

    }

    public void addIBTFile(File file) {

        ibtFiles.add(file);
        ibtInterfaces.put(file, new IBTInterface(file));
        ++index;

    }

    public void removeIBTFile(File file) {

        ibtFiles.remove(file);

    }

    public IBTInterface getIBTInterface(File file) {

        return ibtInterfaces.get(file);

    }

    public ArrayList<IBTVariable> getIbtVariablesArrayList(File file) {

        return ibtInterfaces.get(file).getIbtVariablesArrayList();

    }
    
    public HashMap<String, IBTVariable> getIbtVariablesHashMap(File file) {

        return ibtInterfaces.get(file).getIBTVariablesHashMap();

    }

}
