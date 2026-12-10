import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;

public class ibtInterface {

    private static final int versionInt = 0;
    private static final int tickRateInt = 8;
    private static final int numVariablesInt = 24;
    private static final int varHeaderOffSetInt = 28;
    private static final int frameSizeInt = 36;
    private static final int dataStartInt = 52;
    private static final int numFramesInt = 140;

    //byte sizes

    private static final int typeByteSize = 4;
    private static final int offsetByteSize = 4;
    private static final int countByteSize = 4;
    private static final int countRepresentsTimeByteSize = 1;
    private static final int nameByteSize = 32;
    private static final int descriptionByteSize = 64;
    private static final int unitByteSize = 32;


    //relative offsets

    private static final int typeRelativeOffset = 0;
    private static final int offsetWithinFrameRelativeOffset = 4;
    private static final int elementCountRelativeOffset = 8;
    private static final int countRepresentsTimeRelativeOffset = 12;
    private static final int nameRelativeOffset = 16;
    private static final int descriptionRelativeOffset = 48;
    private static final int unitRelativeOffset = 112;


    private static ByteBuffer buffer;

    public static void main(String[] args) throws Exception {

        byte[] data = Files.readAllBytes(
                Path.of("C:\\Users\\Julia\\Documents\\iRacing\\telemetry\\porsche718gt4_paulricard gp 2026-12-09 18-12-14.ibt"));

        buffer = ByteBuffer.wrap(data);
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int version = buffer.getInt(versionInt);
        int tickRate = buffer.getInt(tickRateInt);
        int numVariables = buffer.getInt(numVariablesInt);
        int varHeaderOffSet = buffer.getInt(varHeaderOffSetInt);

        int frameSize = buffer.getInt(frameSizeInt);
        int dataStart = buffer.getInt(dataStartInt);
        int numFrames = buffer.getInt(numFramesInt);

        printAllVariables(numVariables, varHeaderOffSet);

    }

    public static Object decodeBytes(int byteSize, int varHeaderOffset, int relativeOffSetVar) {

        if (byteSize == 4) {

            int value = buffer.getInt(varHeaderOffset + relativeOffSetVar);

            return value;

        } else if (byteSize == 1){

            boolean bool = buffer.get(varHeaderOffset + relativeOffSetVar) != 0;

            return bool;

        } else {

            byte[] stringBytes = new byte[byteSize];

            for (int i = 0; i < byteSize; i++) {
                stringBytes[i] = buffer.get(varHeaderOffset + relativeOffSetVar + i);
            }

            String string = new String(stringBytes).trim();

            return string;

        }

    }

    public static Object getVariable(int i, int varHeaderOffSet, int purposeRelativeOffset, int purposeByteSize) {

        int position = (144 * i) + purposeRelativeOffset;

        return decodeBytes(purposeByteSize, varHeaderOffSet, position);

    }

    public static float getVariableValueAtFrame(int frame, int frameSize, int dataStart, int varOffSet) {

        return buffer.getFloat(dataStart + (frame * frameSize) + varOffSet);

    }

    public static void printAllVariables(int numVariables, int varHeaderOffSet) {

        for (int i = 0; i < numVariables; i++) {

            Object nameString = getVariable(i, varHeaderOffSet, nameRelativeOffset, nameByteSize);
            Object descriptionString = getVariable(i, varHeaderOffSet, descriptionRelativeOffset, descriptionByteSize);
            Object type = getVariable(i, varHeaderOffSet, typeRelativeOffset, typeByteSize);
            Object unit = getVariable(i, varHeaderOffSet, unitRelativeOffset, unitByteSize);
            Object offsetFrame = getVariable(i, varHeaderOffSet, offsetWithinFrameRelativeOffset, offsetByteSize);
            Object elementCount = getVariable(i, varHeaderOffSet, elementCountRelativeOffset, countByteSize);
            Object countRepTime = getVariable(i, varHeaderOffSet, countRepresentsTimeRelativeOffset, countRepresentsTimeByteSize);

            System.out.println(String.format("%s | %s | %s | Type: %s | Unit: %s | OffsetFrame: %s | Element count %s | CountRepTime %s", 
                i, nameString, descriptionString, type, unit, offsetFrame, elementCount, countRepTime
            ));

            System.out.println("");
        }

    }

}
