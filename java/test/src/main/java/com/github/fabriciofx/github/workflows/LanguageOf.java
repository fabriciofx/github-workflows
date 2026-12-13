/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A language found by its ISO 639-1 code, ignoring case.
 *
 * @since 0.0.1
 */
public final class LanguageOf implements Supplier<Language> {

    /**
     * ISO 639-1 code.
     */
    private final String code;

    /**
     * Ctor.
     *
     * @param code ISO 639-1 code
     */
    public LanguageOf(final String code) {
        this.code = code;
    }

    @Override
    public Language get() {
        final String lower = this.code.toLowerCase(Locale.ROOT);
        final Optional<Language> found = Arrays.stream(Language.values())
            .filter(language -> language.code().equals(lower))
            .findFirst();
        if (found.isEmpty()) {
            throw new IllegalArgumentException(
                String.format("Unknown language: '%s'", this.code)
            );
        }
        return found.get();
    }
}
