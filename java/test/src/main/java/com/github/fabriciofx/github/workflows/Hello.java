/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

/**
 * A greeting of a name in a language.
 *
 * @since 0.0.1
 */
public final class Hello implements Greeting {

    /**
     * Language.
     */
    private final Language language;

    /**
     * Name.
     */
    private final String name;

    /**
     * Ctor.
     *
     * @param name Name
     */
    public Hello(final String name) {
        this(Language.ENGLISH, name);
    }

    /**
     * Ctor.
     *
     * @param language Language
     * @param name Name
     */
    public Hello(final Language language, final String name) {
        this.language = language;
        this.name = name;
    }

    @Override
    public String asString() {
        final String who;
        if (this.name.isBlank()) {
            who = "World";
        } else {
            who = this.name;
        }
        return String.format("%s, %s!", this.language.salute(), who);
    }
}
