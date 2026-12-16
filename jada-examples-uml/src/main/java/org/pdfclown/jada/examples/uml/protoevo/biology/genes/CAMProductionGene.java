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
package org.pdfclown.jada.examples.uml.protoevo.biology.genes;

import java.util.HashMap;
import java.util.Map;
import org.pdfclown.jada.examples.uml.protoevo.biology.CellAdhesion;
import org.pdfclown.jada.examples.uml.protoevo.core.Simulation;

/**
 * @author Dylan Cope
 */
public class CAMProductionGene extends Gene<Map<CellAdhesion.CellAdhesionMolecule, Float>> {
  public CAMProductionGene() {
    super();
  }

  public CAMProductionGene(Map<CellAdhesion.CellAdhesionMolecule, Float> value) {
    super(value);
  }

  @Override
  public boolean canDisable() {
    return true;
  }

  @Override
  public <G extends Gene<Map<CellAdhesion.CellAdhesionMolecule, Float>>> G createNew(
      Map<CellAdhesion.CellAdhesionMolecule, Float> value) {
    return (G) new CAMProductionGene(value);
  }

  @Override
  public Map<CellAdhesion.CellAdhesionMolecule, Float> disabledValue() {
    return getNewValue();
  }

  @Override
  public Map<CellAdhesion.CellAdhesionMolecule, Float> getNewValue() {
    return new HashMap<>();
  }

  @Override
  public String getTraitName() {
    return "CAM Production";
  }

  @Override
  public <G extends Gene<Map<CellAdhesion.CellAdhesionMolecule, Float>>> G mutate(Gene<?>[] genes) {
    Map<CellAdhesion.CellAdhesionMolecule, Float> map = getValue();
    Map<CellAdhesion.CellAdhesionMolecule, Float> newMap = new HashMap<>();
    for (CellAdhesion.CellAdhesionMolecule cam : map.keySet()) {
      if (Simulation.RANDOM.nextBoolean()) {
        newMap.put(cam, map.get(cam));
      } else {
        newMap.put(cam, Simulation.RANDOM.nextFloat());
      }
    }
    CellAdhesion.CellAdhesionMolecule newCAM = CellAdhesion.randomCAM();
    newMap.put(newCAM, Simulation.RANDOM.nextFloat());
    return createNew(newMap, getNumMutations() + 1);
  }

  @Override
  public String valueString() {
    Map<CellAdhesion.CellAdhesionMolecule, Float> map = getValue();
    StringBuilder str = new StringBuilder();
    for (CellAdhesion.CellAdhesionMolecule cam : map.keySet())
      str.append(cam.toString()).append(";")
          .append(map.get(cam).toString()).append(";")
          .append(cam.getJunctionType().toString().charAt(0));
    return str.toString();
  }
}
