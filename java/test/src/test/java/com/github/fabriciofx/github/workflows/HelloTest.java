/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests for {@link Hello}.
 *
 * @since 0.0.1
 */
final class HelloTest {

    @Test
    void greetsNameInLanguage() {
        MatcherAssert.assertThat(
            "Name is not greeted in the language",
            new Hello(Language.PORTUGUESE, "Ana").asString(),
            Matchers.equalTo("Olá, Ana!")
        );
    }

    @Test
    void greetsInEnglishByDefault() {
        MatcherAssert.assertThat(
            "Name is not greeted in English",
            new Hello("Bob").asString(),
            Matchers.equalTo("Hello, Bob!")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t"})
    void greetsWorldWhenNameIsBlank(final String name) {
        MatcherAssert.assertThat(
            "World is not greeted when the name is blank",
            new Hello(Language.GERMAN, name).asString(),
            Matchers.equalTo("Hallo, World!")
        );
    }
}
