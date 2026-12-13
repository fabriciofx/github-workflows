/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link HelloWorld}.
 *
 * @since 0.0.1
 */
final class HelloWorldTest {

    @Test
    void greetsNamesInGivenLanguage() {
        Assertions.assertDoesNotThrow(
            () -> HelloWorld.main("es", "Ana", "Bia"),
            "Command line cannot greet names in a language"
        );
    }

    @Test
    void greetsNobodyWithoutArguments() {
        Assertions.assertDoesNotThrow(
            () -> HelloWorld.main(),
            "Command line cannot run without arguments"
        );
    }

    @Test
    void cannotGreetInUnknownLanguage() {
        Assertions.assertThrows(
            IllegalArgumentException.class,
            () -> HelloWorld.main("xx", "Ana"),
            "Command line greets in an unknown language"
        );
    }
}
