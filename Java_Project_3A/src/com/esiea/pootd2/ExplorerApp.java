package com.esiea.pootd2;

import com.esiea.pootd2.UnitTest.*;
import com.esiea.pootd2.controllers.*;
import com.esiea.pootd2.interfaces.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ExplorerApp {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        /* Exécution de mes TU */
        UnitTest unit = new UnitTest();
        // unit.Etape1();
        // unit.Etape4();
        // unit.Etape5();
        // unit.Etape6();

        /* Runneur */
        IExplorerController controller = new ExplorerController();
        TextInterface interfacegraph = new TextInterface(controller);
        interfacegraph.run();
    }
}