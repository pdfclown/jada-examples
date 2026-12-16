/*
  SPDX-FileCopyrightText: 2023 Dylan Cope

  SPDX-License-Identifier: MIT
*/

/*
  CHANGES TO THE ORIGINAL FILE

  SPDX-FileCopyrightText: 2025-2026 Stefano Chizzolini and contributors

  SPDX-License-Identifier: MIT-0

  Changes: adaptation for jada-examples-uml
 */
package org.pdfclown.jada.examples.uml.protoevo.core;

import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import org.pdfclown.jada.examples.uml.protoevo.ui.Window;
import org.pdfclown.jada.examples.uml.protoevo.ui.components.TextStyle;
import org.pdfclown.jada.examples.uml.protoevo.ui.simulation.SimulationController;
import org.pdfclown.jada.examples.uml.protoevo.ui.simulation.SimulationRenderer;

/**
 * @author Dylan Cope
 */
public class Application {
  public static Simulation simulation;
  public static Window window;

  public static void exit() {
    System.exit(0);
  }

  public static void main(String[] args) {
    Map<String, String> argsMap = parseArgs(args);
    run(argsMap);
  }

  public static Map<String, String> parseArgs(String[] args) {
    Map<String, String> argsMap = new HashMap<>();
    for (String arg : args) {
      String[] split = arg.split("=");
      if (split.length == 2) {
        if (!split[1].equals(""))
          argsMap.put(split[0], split[1]);
      }
    }
    return argsMap;
  }

  public static void run(Map<String, String> args) {
    if (args.containsKey("-save"))
      simulation = new Simulation(args.get("-save"));
    else
      simulation = new Simulation();

    try {
      if (!(Boolean.parseBoolean(args.getOrDefault("noui", "false")))) {
        TextStyle.loadFonts();
        window = new Window("Evolving Protozoa");
        simulation.getREPL().setWindow(window);
        SimulationRenderer renderer = new SimulationRenderer(simulation, window);
        SimulationController controller = new SimulationController(window, simulation, renderer);
        window.set(renderer, controller);

        SwingUtilities.invokeLater(window);
      }

      simulation.simulate();
    } catch (Exception e) {
      simulation.close();
      throw e;
    }
  }
}
