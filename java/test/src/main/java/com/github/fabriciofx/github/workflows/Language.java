/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

/**
 * A language that knows how to salute.
 *
 * @since 0.0.1
 */
public enum Language {

    /**
     * German.
     */
    GERMAN("de", "Hallo"),

    /**
     * English.
     */
    ENGLISH("en", "Hello"),

    /**
     * Spanish.
     */
    SPANISH("es", "Hola"),

    /**
     * Portuguese.
     */
    PORTUGUESE("pt", "Olá");

    /**
     * ISO 639-1 code.
     */
    private final String code;

    /**
     * Salute.
     */
    private final String salute;

    /**
     * Ctor.
     *
     * @param code ISO 639-1 code
     * @param salute Salute
     */
    Language(final String code, final String salute) {
        this.code = code;
        this.salute = salute;
    }

    /**
     * Salute of this language.
     *
     * @return The salute
     */
    public String salute() {
        return this.salute;
    }

    /**
     * ISO 639-1 code of this language.
     *
     * @return The code
     */
    public String code() {
        return this.code;
    }
}
