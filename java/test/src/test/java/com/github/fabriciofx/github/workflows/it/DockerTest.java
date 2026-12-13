/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
package com.github.fabriciofx.github.workflows.it;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;

/**
 * Tests that run a Docker container, when Docker is available.
 *
 * @since 0.0.1
 */
@EnabledOnOs(OS.LINUX)
final class DockerTest {

    @Test
    @Timeout(value = 5, unit = TimeUnit.MINUTES)
    void runsContainerThatGreets() throws IOException {
        Assumptions.assumeTrue(
            DockerTest.run("docker", "info").isPresent(),
            "Docker is not available"
        );
        MatcherAssert.assertThat(
            "Container does not greet",
            DockerTest.run("docker", "run", "--rm", "hello-world").orElse(""),
            Matchers.containsString("Hello from Docker!")
        );
    }

    private static Optional<String> run(final String... command)
        throws IOException {
        final Process process = new ProcessBuilder(command)
            .redirectErrorStream(true)
            .start();
        final Optional<String> result;
        try (InputStream stream = process.getInputStream()) {
            result = Optional.of(
                new String(stream.readAllBytes(), StandardCharsets.UTF_8)
            ).filter(output -> process.onExit().join().exitValue() == 0);
        } finally {
            process.destroy();
        }
        return result;
    }
}
