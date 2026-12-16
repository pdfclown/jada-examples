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

import java.awt.*;
import java.io.Serializable;
import org.pdfclown.jada.examples.uml.protoevo.core.Simulation;

/**
 * @author Dylan Cope
 */
public class ProtozoaColorGene extends Gene<Color> implements Serializable {
  public static final long serialVersionUID = -1821863048303900554L;

  public ProtozoaColorGene() {
    super();
  }

  public ProtozoaColorGene(Color value) {
    super(value);
  }

  @Override
  public boolean canDisable() {
    return true;
  }

  @Override
  public <G extends Gene<Color>> G createNew(Color value) {
    return (G) new ProtozoaColorGene(value);
  }

  @Override
  public Color disabledValue() {
    return Color.WHITE.darker();
  }

  @Override
  public Color getNewValue() {
    Color color = getValue();
    int minVal = 80;
    int maxVal = 150;
    if (color == null)
      return new Color(
          minVal + Simulation.RANDOM.nextInt(maxVal),
          minVal + Simulation.RANDOM.nextInt(maxVal),
          minVal + Simulation.RANDOM.nextInt(maxVal));

    float p = Simulation.RANDOM.nextFloat();
    int valChange = -15 + Simulation.RANDOM.nextInt(30);

    if (p < 1 / 3f) {
      int v = Math.max(Math.min(color.getRed() + valChange, maxVal), minVal);
      return new Color(v, color.getGreen(), color.getBlue());
    } else if (p < 2 / 3f) {
      int v = Math.max(Math.min(color.getGreen() + valChange, maxVal), minVal);
      return new Color(color.getRed(), v, color.getBlue());
    } else {
      int v = Math.max(Math.min(color.getBlue() + valChange, maxVal), minVal);
      return new Color(color.getRed(), color.getGreen(), v);
    }
  }

  @Override
  public String getTraitName() {
    return "Colour";
  }

  @Override
  public String valueString() {
    Color value = getValue();
    return value.getRed() + ";" + value.getGreen() + ";" + value.getBlue();
  }
}