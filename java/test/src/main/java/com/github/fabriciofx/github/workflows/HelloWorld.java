/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import java.util.Arrays;

/**
 * Prints greetings for the names given in the command line.
 *
 * @since 0.0.1
 */
public final class HelloWorld {

    /**
     * Ctor.
     */
    private HelloWorld() {
    }

    /**
     * Entry point.
     *
     * @param args Language code followed by names
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public static void main(final String... args) {
        final Language language;
        if (args.length == 0) {
            language = Language.ENGLISH;
        } else {
            language = new LanguageOf(args[0]).get();
        }
        final Iterable<Greeting> greetings = new Greetings(
            language,
            Arrays.asList(args).subList(Math.min(1, args.length), args.length)
        );
        for (final Greeting greeting : greetings) {
            System.out.println(greeting.asString());
        }
    }
}
