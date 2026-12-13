/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

/**
 * A greeting that can be shown as text.
 *
 * @since 0.0.1
 */
@FunctionalInterface
public interface Greeting {

    /**
     * Text of the greeting.
     *
     * @return The text
     */
    String asString();
}
