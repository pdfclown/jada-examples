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

/**
 * @author Dylan Cope
 */
public @interface GeneticFloatTrait {
  float max() default Float.MAX_VALUE;

  float min() default Float.MIN_VALUE;

  float value() default 0;
}
