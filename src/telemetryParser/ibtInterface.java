package telemetryParser;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;

/*

The purpose of this class is to create an interface to access variables within an IBT file. This allows us to get data which can be turned put in to data structures
which can be used for a variety of different things. This just serves as a way to interact with the IBT file in a human like manner.

*/

public class IBTInterface {

    // InterfaceID

    private File file;

    // File Header Offsets

    private static final int versionInt = 0;
    private static final int tickRateInt = 8;
    private static final int sessionInfolenInt = 16;
    private static final int sessionInfoOffsetInt = 20;
    private static final int numVariablesInt = 24;
    private static final int varHeaderOffSetInt = 28;
    private static final int frameSizeInt = 36;
    private static final int dataStartInt = 52;
    private static final int numFramesInt = 140;

    // Byte Sizes

    private static final int typeByteSize = 4;
    private static final int offsetByteSize = 4;
    private static final int countByteSize = 4;
    private static final int countRepresentsTimeByteSize = 1;
    private static final int nameByteSize = 32;
    private static final int descriptionByteSize = 64;
    private static final int unitByteSize = 32;

    // Variable Header Relative Offsets

    private static final int typeRelativeOffset = 0;
    private static final int offsetWithinFrameRelativeOffset = 4;
    private static final int elementCountRelativeOffset = 8;
    private static final int countRepresentsTimeRelativeOffset = 12;
    private static final int nameRelativeOffset = 16;
    private static final int descriptionRelativeOffset = 48;
    private static final int unitRelativeOffset = 112;

    // Misc

    private static final int boolTypeInt = 1;
    private static final int intTypeInt = 2;
    private static final int thirtyTwoBitInt = 3;
    private static final int floatTypeInt = 4;
    private static final int longTypeInt = 5;

    // Necessary Variables

    @SuppressWarnings("unused")
    private int version;
    @SuppressWarnings("unused")
    private int tickRate;
    private int numVariables;
    private int varHeaderOffSet;
    private int sessionInfoLength;
    private int sessionInfoOffset;
    private int frameSize;
    private int dataStart;
    private int numFrames;

    private ByteBuffer buffer;

    // Variable HashTable

    private HashMap<String, IBTVariable> ibtVariableHashMap = new HashMap<>();
    private ArrayList<IBTVariable> ibtVariableArrayList = new ArrayList<>();

    // lapTimes

    ArrayList<Lap> lapsArray = new ArrayList<>();


    // Constructor

    public IBTInterface(File inputFile) {

        file = inputFile;

        InputStream fileInputStream = null;

        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        BufferedInputStream bis = new BufferedInputStream(fileInputStream);
        byte[] data = null;

        try {
            data = bis.readAllBytes();
        } catch (Exception e) {
            System.err.println(e);
        }

        buffer = ByteBuffer.wrap(data);
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        version = buffer.getInt(versionInt);
        tickRate = buffer.getInt(tickRateInt);
        numVariables = buffer.getInt(numVariablesInt);
        sessionInfoLength = buffer.getInt(sessionInfolenInt);
        sessionInfoOffset = buffer.getInt(sessionInfoOffsetInt);
        varHeaderOffSet = buffer.getInt(varHeaderOffSetInt);

        frameSize = buffer.getInt(frameSizeInt);
        dataStart = buffer.getInt(dataStartInt);
        numFrames = buffer.getInt(numFramesInt);

        createAllIBTVariables();
        createLapTimesStrings();

    }

    public File getFile() {
        return file;
    }

    public String getSessionInfo() {
        return (String) decodeBytes(sessionInfoLength, sessionInfoOffset);
    }

    public Object decodeBytes(int infoTypeByteSize, int relativeOffSetVar) {

        if (infoTypeByteSize == 4) {

            int value = buffer.getInt(varHeaderOffSet + relativeOffSetVar);

            return value;

        } else if (infoTypeByteSize == 1) {

            boolean bool = buffer.get(varHeaderOffSet + relativeOffSetVar) != 0;

            return bool;

        } else if (infoTypeByteSize == sessionInfoLength) {

            byte[] stringBytes = new byte[infoTypeByteSize];

            for (int i = 0; i < infoTypeByteSize; i++) {
                stringBytes[i] = buffer.get(relativeOffSetVar + i);
            }

            String string = new String(stringBytes).trim();

            return string;

        } else {

            byte[] stringBytes = new byte[infoTypeByteSize];

            for (int i = 0; i < infoTypeByteSize; i++) {
                stringBytes[i] = buffer.get(varHeaderOffSet + relativeOffSetVar + i);
            }

            String string = new String(stringBytes).trim();

            return string;

        }

    }

    public Object getVariableInfo(int varOffSet, int infoRelativeOffset, int infoByteSize) {

        int position = (144 * varOffSet) + infoRelativeOffset;

        return decodeBytes(infoByteSize, position);

    }

    public IBTVariable stringToIBTVariable(String string) {

        return ibtVariableHashMap.get(string);

    }

    public Object getVariableValueAtFrame(int frame, IBTVariable variable) {

        // Needs a way to understand whether to get a float, int, string or whatever
        // else

        // Use the variable type to then get which one to use

        int typeIndex = variable.getType();

        int position = dataStart + (frame * frameSize) + variable.getOffsetFrame();

        Object result = null;

        if (typeIndex == boolTypeInt) {
            result = buffer.get(position);
        } else if (typeIndex == intTypeInt || typeIndex == thirtyTwoBitInt) {
            result = buffer.getInt(position);
        } else if (typeIndex == floatTypeInt) {
            result = buffer.getFloat(position);
        } else if (typeIndex == longTypeInt) {
            result = buffer.getLong(position);
        }

        return result;

    }

    public void createAllIBTVariables() {

        for (int i = 0; i < numVariables; i++) {

            String nameString = (String) getVariableInfo(i, nameRelativeOffset, nameByteSize);
            String descriptionString = (String) getVariableInfo(i, descriptionRelativeOffset, descriptionByteSize);
            int type = (int) getVariableInfo(i, typeRelativeOffset, typeByteSize);
            String unit = (String) getVariableInfo(i, unitRelativeOffset, unitByteSize);
            int offsetFrame = (int) getVariableInfo(i, offsetWithinFrameRelativeOffset, offsetByteSize);
            int elementCount = (int) getVariableInfo(i, elementCountRelativeOffset, countByteSize);
            boolean countRepTime = (boolean) getVariableInfo(i, countRepresentsTimeRelativeOffset,
                    countRepresentsTimeByteSize);

            ibtVariableHashMap.put(nameString, new IBTVariable(nameString, descriptionString, type, unit, offsetFrame,
                    elementCount, countRepTime));

            ibtVariableArrayList.add(new IBTVariable(nameString, descriptionString, type, unit, offsetFrame,
                elementCount, countRepTime));

        }
    }

    public HashMap<String, IBTVariable> getIBTVariablesHashMap() {
        return ibtVariableHashMap;
    }

    public ArrayList<IBTVariable> getIbtVariablesArrayList() {
        return ibtVariableArrayList;
    }

    public void createLapTimesStrings() {

        addLapToLapString(0, true);

        int count = 0;
        int incidentCount = 0;
        boolean valid = true;

        for (int i = 0; i < numFrames; i++) {

            if (incidentCount < (int) getVariableValueAtFrame(i, ibtVariableHashMap.get("PlayerIncidents"))) {
                ++incidentCount;
                valid = false;
            }

            if (i + 1 < numFrames) {
                if (count < (int) getVariableValueAtFrame(i + 1, ibtVariableHashMap.get("Lap"))) {
                    lapsArray.get(count).setLapEndFrame(i);
                }
            } else {
                lapsArray.get(count).setLapEndFrame(numFrames);
            }

            if (count == (int) getVariableValueAtFrame(i, ibtVariableHashMap.get("Lap"))) {
                ++i;
            } else if (count < (int) getVariableValueAtFrame(i, ibtVariableHashMap.get("Lap"))) {
                addLapToLapString(i, valid);
                valid = true;
                ++count;
                ++i;
            } else {
                break;
            }

        }

        System.out.println(lapsArray.toString());

    }

    private void addLapToLapString(int frame, boolean valid) {

        lapsArray.add(new Lap(getVariableValueAtFrame(frame, ibtVariableHashMap.get("Lap")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("LapLastLapTime")), valid,
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("TrackTemp")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("AirTemp")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("RelativeHumidity")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("FuelLevel")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("WindVel")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("WindDir")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("Precipitation")),
                getVariableValueAtFrame(frame, ibtVariableHashMap.get("TrackWetness")), frame, this));

    }

    public ArrayList<Lap> getLaps() {
        return lapsArray;
    }

}