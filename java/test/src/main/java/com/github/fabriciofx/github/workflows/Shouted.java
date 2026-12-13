/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import java.util.Locale;

/**
 * A greeting shouted in upper case.
 *
 * @since 0.0.1
 */
public final class Shouted implements Greeting {

    /**
     * Origin.
     */
    private final Greeting origin;

    /**
     * Ctor.
     *
     * @param origin Greeting to shout
     */
    public Shouted(final Greeting origin) {
        this.origin = origin;
    }

    @Override
    public String asString() {
        return this.origin.asString().toUpperCase(Locale.ROOT);
    }
}
