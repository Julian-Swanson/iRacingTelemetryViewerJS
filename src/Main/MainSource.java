package Main;
import telemetryAnalyzer.*;
import telemetryParser.*;

public class MainSource {
    
    public static IBTContainer ibtContainer;
    public static LapsContainer lapsContainer;
    public static void main(String[] args) {
        
        new MainFrame();
        ibtContainer = new IBTContainer();
        lapsContainer = new LapsContainer();
        new VariablesFrame();

        //new AnalysisGraphFrame();

    }

}
