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

import java.io.Serializable;

/**
 * @author Dylan Cope
 */
public class ProtozoaMaxTurnGene extends BoundedFloatGene implements Serializable {
  public ProtozoaMaxTurnGene() {
    super((float) Math.toRadians(1), (float) Math.toRadians(6));
  }

  public ProtozoaMaxTurnGene(Float value) {
    super((float) Math.toRadians(1), (float) Math.toRadians(6), value);
  }

  @Override
  public <G extends Gene<Float>> G createNew(Float value) {
    return (G) new ProtozoaMaxTurnGene(value);
  }

  @Override
  public String getTraitName() {
    return "Max Turn";
  }
}
