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
package org.pdfclown.jada.examples.uml.protoevo.biology;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

/**
 * @author Dylan Cope
 */
public abstract class ConstructionProject implements Serializable {
  private static final long serialVersionUID = 1L;

  private final float requiredMass;
  private final float requiredEnergy;
  private float timeSpent;
  private final float timeToComplete;
  private final Map<Food.ComplexMolecule, Float> requiredComplexMolecules;

  /**
   * @param requiredMass
   *          required mass to contribute to project
   * @param requiredEnergy
   *          required energy to contribute to project
   * @param timeToComplete
   *          required time to contribute to project
   * @param requiredComplexMolecules
   *          required complex molecules to contribute to project
   */
  public ConstructionProject(float requiredMass,
      float requiredEnergy,
      float timeToComplete,
      Map<Food.ComplexMolecule, Float> requiredComplexMolecules) {
    this.requiredMass = requiredMass;
    this.requiredComplexMolecules = requiredComplexMolecules;
    this.timeToComplete = timeToComplete;
    this.requiredEnergy = requiredEnergy;
  }

  public boolean canMakeProgress(float availableEnergy,
      float availableMass,
      Map<Food.ComplexMolecule, Float> availableComplexMolecules,
      float delta) {
    if (availableEnergy < energyToMakeProgress(delta) || availableMass < massToMakeProgress(delta))
      return false;
    if (requiresComplexMolecules() && availableComplexMolecules != null)
      for (Food.ComplexMolecule molecule : getRequiredMolecules()) {
        float available = availableComplexMolecules.getOrDefault(molecule, 0f);
        if (available < complexMoleculesToMakeProgress(delta, molecule))
          return false;
      }
    return true;
  }

  public float complexMoleculesToMakeProgress(float delta, Food.ComplexMolecule molecule) {
    float amount = getRequiredComplexMoleculeAmount(molecule);
    return delta * amount / timeToComplete;
  }

  public float energyToMakeProgress(float delta) {
    return delta * requiredEnergy / timeToComplete;
  }

  public float getProgress() {
    return Math.max(Math.min(timeSpent / timeToComplete, 1f), 0f);
  }

  public float getRequiredComplexMoleculeAmount(Food.ComplexMolecule molecule) {
    return requiredComplexMolecules.getOrDefault(molecule, 0f);
  }

  public float getRequiredMass() {
    return requiredMass;
  }

  public Collection<Food.ComplexMolecule> getRequiredMolecules() {
    return requiredComplexMolecules.keySet();
  }

  public float massToMakeProgress(float delta) {
    return delta * requiredMass / timeToComplete;
  }

  public boolean notFinished() {
    return timeSpent < timeToComplete;
  }

  /**
   * Make progress on the project
   *
   * @param delta
   *          Change in time
   */
  public void progress(float delta) {
    timeSpent = Math.min(timeSpent + delta, timeToComplete);
  }

  public boolean requiresComplexMolecules() {
    return requiredComplexMolecules != null && !requiredComplexMolecules.isEmpty();
  }
}