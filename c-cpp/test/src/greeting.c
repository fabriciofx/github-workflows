/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
#include <stdio.h>
#include <string.h>

#include "greeting.h"

struct greeting_entry {
    const char *code;
    const char *salute;
};

static const struct greeting_entry GREETING_TABLE[GREETING_LANGUAGES] = {
    { "de", "Hallo" },
    { "en", "Hello" },
    { "es", "Hola" },
    { "fr", "Bonjour" },
    { "it", "Ciao" },
    { "pt", "Ol\xc3\xa1" },
};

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

const char *
greeting_salute(greeting_language language)
{
    if ((int) language < 0 || language >= GREETING_LANGUAGES) {
        return GREETING_TABLE[GREETING_ENGLISH].salute;
    }
    return GREETING_TABLE[language].salute;
}

int
greeting_message(char *buffer, size_t size, greeting_language language,
    const char *name)
{
    const char *who = name != NULL && strlen(name) > 0 ? name : "World";
    int written = snprintf(buffer, size, "%s, %s!", greeting_salute(language),
        who);
    if (written < 0 || (size_t) written >= size) {
        return -1;
    }
    return written;
}

int
greeting_language_parse(const char *code, greeting_language *language)
{
    int index;
    for (index = 0; index < GREETING_LANGUAGES; index++) {
        if (strcmp(GREETING_TABLE[index].code, code) == 0) {
            *language = (greeting_language) index;
            return 0;
        }
    }
    return -1;
}

void
greeting_languages(FILE *out)
{
    languages_print(out);
}
