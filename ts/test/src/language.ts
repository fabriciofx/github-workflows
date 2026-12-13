// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

export type LanguageCode = "de" | "en" | "es" | "fr" | "it" | "pt";

export interface Language {
    readonly code: LanguageCode;
    readonly name: string;
    readonly salute: string;
}

export const LANGUAGES: ReadonlyArray<Language> = [
    { code: "de", name: "German", salute: "Hallo" },
    { code: "en", name: "English", salute: "Hello" },
    { code: "es", name: "Spanish", salute: "Hola" },
    { code: "fr", name: "French", salute: "Bonjour" },
    { code: "it", name: "Italian", salute: "Ciao" },
    { code: "pt", name: "Portuguese", salute: "Olá" },
];

export function isLanguageCode(code: string): code is LanguageCode {
    return LANGUAGES.some((language) => language.code === code);
}
