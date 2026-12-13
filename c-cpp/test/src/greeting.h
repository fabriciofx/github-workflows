/*
 * SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
 * SPDX-License-Identifier: MIT
 */
#ifndef GREETING_H
#define GREETING_H

#include <stddef.h>
#include <stdio.h>

typedef enum {
    GREETING_GERMAN,
    GREETING_ENGLISH,
    GREETING_SPANISH,
    GREETING_FRENCH,
    GREETING_ITALIAN,
    GREETING_PORTUGUESE,
    GREETING_LANGUAGES
} greeting_language;

const char *greeting_salute(greeting_language language);

int greeting_message(char *buffer, size_t size, greeting_language language,
    const char *name);

int greeting_language_parse(const char *code, greeting_language *language);

void greeting_languages(FILE *out);

#endif
