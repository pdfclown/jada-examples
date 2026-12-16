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
public class ProtozoaFOVGene extends BoundedFloatGene implements Serializable {
  public ProtozoaFOVGene() {
    super((float) Math.toRadians(20), (float) Math.toRadians(300));
  }

  public ProtozoaFOVGene(Float value) {
    super((float) Math.toRadians(20), (float) Math.toRadians(300), value);
  }

  @Override
  public BoundedFloatGene createNew(Float value) {
    return new ProtozoaFOVGene(value);
  }

  @Override
  public String getTraitName() {
    return "Retina FoV";
  }
}
