/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Shouted}.
 *
 * @since 0.0.1
 */
final class ShoutedTest {

    @Test
    void shoutsGreetingInUpperCase() {
        MatcherAssert.assertThat(
            "Greeting is not shouted",
            new Shouted(new Hello(Language.SPANISH, "Íris")).asString(),
            Matchers.equalTo("HOLA, ÍRIS!")
        );
    }
}
