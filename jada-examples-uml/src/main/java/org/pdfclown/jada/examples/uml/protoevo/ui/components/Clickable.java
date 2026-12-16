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
package org.pdfclown.jada.examples.uml.protoevo.ui.components;

/**
 * @author Dylan Cope
 */
public interface Clickable extends UIComponent {
  void activate();

  void deactivate();

  boolean isActive();

  default boolean isInClickRegion(int mouseX, int mouseY) {
    return inBounds(mouseX, mouseY);
  }

  void onClick();
}
