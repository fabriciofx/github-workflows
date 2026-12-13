/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
#include <stdio.h>
#include <stdlib.h>

#include "config.h"
#include "greeting.h"

//simian-off
static const char *LANGUAGE_CODES[] = {
    "de",
    "en",
    "es",
    "fr",
    "it",
    "pt",
};

static const char *LANGUAGE_NAMES[] = {
    "German",
    "English",
    "Spanish",
    "French",
    "Italian",
    "Portuguese",
};

static void
languages_print(FILE *out)
{
    size_t index;
    for (index = 0; index < sizeof(LANGUAGE_CODES) / sizeof(*LANGUAGE_CODES);
        index++) {
        fprintf(out, "  %s: %s\n", LANGUAGE_CODES[index],
            LANGUAGE_NAMES[index]);
    }
}
//simian-on

static void
usage(FILE *out, const char *program)
{
    fprintf(out, "Usage: %s [language] [name]\n", program);
    fprintf(out, "Languages:\n");
    languages_print(out);
}

int
main(int argc, char *argv[])
{
    greeting_language language = GREETING_ENGLISH;
    char message[128];
    const char *name = argc > 2 ? argv[2] : "World";
    if (argc > 1 && greeting_language_parse(argv[1], &language) != 0) {
        fprintf(stderr, "Unknown language: %s\n", argv[1]);
        usage(stderr, argv[0]);
        return EXIT_FAILURE;
    }
    if (greeting_message(message, sizeof(message), language, name) < 0) {
        fprintf(stderr, "Name is too long: %s\n", name);
        return EXIT_FAILURE;
    }
    printf("%s (%s %s)\n", message, PACKAGE_NAME, PACKAGE_VERSION);
    return EXIT_SUCCESS;
}
