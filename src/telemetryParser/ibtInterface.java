package telemetryParser;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;

/*

The purpose of this class is to create an interface to access variables within an IBT file. This allows us to get data which can be turned put in to data structures
which can be used for a variety of different things. This just serves as a way to interact with the IBT file in a human like manner.

*/

public class ibtInterface {

    // InterfaceID

    private int interfaceID;
    private File file;

    //File Header Offsets

    private static final int versionInt = 0;
    private static final int tickRateInt = 8;
    private static final int sessionInfolenInt = 16;
    private static final int sessionInfoOffsetInt = 20;
    private static final int numVariablesInt = 24;
    private static final int varHeaderOffSetInt = 28;
    private static final int frameSizeInt = 36;
    private static final int dataStartInt = 52;
    private static final int numFramesInt = 140;

    //Byte Sizes

    private static final int typeByteSize = 4;
    private static final int offsetByteSize = 4;
    private static final int countByteSize = 4;
    private static final int countRepresentsTimeByteSize = 1;
    private static final int nameByteSize = 32;
    private static final int descriptionByteSize = 64;
    private static final int unitByteSize = 32;

    //Variable Header Relative Offsets

    private static final int typeRelativeOffset = 0;
    private static final int offsetWithinFrameRelativeOffset = 4;
    private static final int elementCountRelativeOffset = 8;
    private static final int countRepresentsTimeRelativeOffset = 12;
    private static final int nameRelativeOffset = 16;
    private static final int descriptionRelativeOffset = 48;
    private static final int unitRelativeOffset = 112;

    // necessary variables

    private int version;
    private int tickRate;
    private int numVariables;
    private int varHeaderOffSet;
    private int sessionInfoLength;
    private int sessionInfoOffset;
    private int frameSize;
    private int dataStart;
    private int numFrames;

    private ByteBuffer buffer;

    public ibtInterface(File inputFile, int iD) {

        interfaceID = iD;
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

        System.out.println(getSessionInfo());

    }

    public int getIndex() {
        return interfaceID;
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

        } else {

            byte[] stringBytes = new byte[infoTypeByteSize];

            for (int i = 0; i < infoTypeByteSize; i++) {
                stringBytes[i] = buffer.get(varHeaderOffSet + relativeOffSetVar + i);
            }

            String string = new String(stringBytes).trim();

            return string;

        }

    }

    public Object getVariableInfo(int i, int infoRelativeOffset, int infoByteSize) {

        int position = (144 * i) + infoRelativeOffset;

        return decodeBytes(infoByteSize, position);

    }

    public float getVariableValueAtFrame(int frame, int varOffSet) {

        return buffer.getFloat(dataStart + (frame * frameSize) + varOffSet);

    }



    public void printAllVariables() {

        for (int i = 0; i < numVariables; i++) {

            Object nameString = getVariableInfo(i, nameRelativeOffset, nameByteSize);
            Object descriptionString = getVariableInfo(i, descriptionRelativeOffset, descriptionByteSize);
            Object type = getVariableInfo(i, typeRelativeOffset, typeByteSize);
            Object unit = getVariableInfo(i, unitRelativeOffset, unitByteSize);
            Object offsetFrame = getVariableInfo(i, offsetWithinFrameRelativeOffset, offsetByteSize);
            Object elementCount = getVariableInfo(i, elementCountRelativeOffset, countByteSize);
            Object countRepTime = getVariableInfo(i, countRepresentsTimeRelativeOffset,
                    countRepresentsTimeByteSize);

            System.out.println(String.format(
                    "%s | %s | %s | Type: %s | Unit: %s | OffsetFrame: %s | Element count %s | CountRepTime %s",
                    i, nameString, descriptionString, type, unit, offsetFrame, elementCount, countRepTime));

            System.out.println("");
        }

    }

}