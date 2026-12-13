/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Tests for {@link LanguageOf}.
 *
 * @since 0.0.1
 */
final class LanguageOfTest {

    @ParameterizedTest
    @CsvSource({"de, GERMAN", "EN, ENGLISH", "Es, SPANISH", "pt, PORTUGUESE"})
    void findsLanguageByCodeIgnoringCase(
        final String code, final Language expected
    ) {
        MatcherAssert.assertThat(
            "Language is not found by its code",
            new LanguageOf(code).get(),
            Matchers.equalTo(expected)
        );
    }

    @Test
    void cannotFindUnknownLanguage() {
        Assertions.assertThrows(
            IllegalArgumentException.class,
            () -> new LanguageOf("xx").get(),
            "Unknown language is found"
        );
    }
}
