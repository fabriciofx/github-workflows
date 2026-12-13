/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import java.util.Iterator;
import java.util.List;

/**
 * Greetings of many names in a language.
 *
 * @since 0.0.1
 */
public final class Greetings implements Iterable<Greeting> {

    /**
     * Language.
     */
    private final Language language;

    /**
     * Names.
     */
    private final List<String> names;

    /**
     * Ctor.
     *
     * @param language Language
     * @param names Names
     */
    public Greetings(final Language language, final String... names) {
        this(language, List.of(names));
    }

    /**
     * Ctor.
     *
     * @param language Language
     * @param names Names
     */
    public Greetings(final Language language, final List<String> names) {
        this.language = language;
        this.names = names;
    }

    @Override
    public Iterator<Greeting> iterator() {
        return this.names.stream()
            .<Greeting>map(name -> new Hello(this.language, name))
            .iterator();
    }
}
