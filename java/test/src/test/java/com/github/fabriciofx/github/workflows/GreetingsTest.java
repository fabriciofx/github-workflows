/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows;

import java.util.ArrayList;
import java.util.List;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Greetings}.
 *
 * @since 0.0.1
 */
final class GreetingsTest {

    @Test
    void greetsEveryNameInOrder() {
        final List<String> texts = new ArrayList<>(2);
        for (final Greeting greeting : new Greetings(Language.ENGLISH, "A", "B")) {
            texts.add(greeting.asString());
        }
        MatcherAssert.assertThat(
            "Names are not greeted in order",
            texts,
            Matchers.contains("Hello, A!", "Hello, B!")
        );
    }

    @Test
    void cannotGreetWithoutNames() {
        MatcherAssert.assertThat(
            "Greetings exist without names",
            new Greetings(Language.ENGLISH, List.of()),
            Matchers.emptyIterable()
        );
    }
}
