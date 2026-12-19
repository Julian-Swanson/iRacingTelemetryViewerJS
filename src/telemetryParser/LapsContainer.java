package telemetryParser;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;

public class LapsContainer {

    private ArrayList<Lap> lapsArray;
    private ArrayList<IBTVariable> commonVariables;

    public LapsContainer() {
        lapsArray = new ArrayList<>();
        commonVariables = new ArrayList<>();
    }

    public void addLap(Lap lap) {
        
        Random rand = new Random();

        int r = (int) rand.nextInt(256);
        int g = (int) rand.nextInt(256);
        int b = (int) rand.nextInt(256);

        lap.setColor(new Color(r, g, b));
        lapsArray.add(lap);
        findCommonVariables();
    }

    public void removeLap(Lap lap) {
        lapsArray.remove(lap);
        findCommonVariables();
    }

    public ArrayList<Lap> getLaps() {
        return lapsArray;
    }


    public int getVariablesSize() {
        return commonVariables.size();
    }

    public ArrayList<IBTVariable> getCommonVariables() {
        return commonVariables;
    }

    private void findCommonVariables() {



        for (Lap lapPrimary : lapsArray) {
            for (Lap lapSecondary : lapsArray) {
                if (lapPrimary.getIbtInterface() != lapSecondary.getIbtInterface()) {
                    for (IBTVariable variablePrimary : lapPrimary.getIbtInterface().getIbtVariablesArrayList()) {
                        for (IBTVariable variableSecondary : lapSecondary.getIbtInterface().getIbtVariablesArrayList()) {
                            if (variablePrimary == variableSecondary) {
                                commonVariables.add(variablePrimary);
                            } else {
                                try {
                                    commonVariables.remove(variablePrimary);
                                } catch (Exception e) {
                                }
                            }
                        }
                    }
                } else {
                    commonVariables = lapPrimary.getIbtInterface().getIbtVariablesArrayList();
                }
            }

        }

    }

}
