// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

import { LANGUAGES, type Language, type LanguageCode } from "./language.ts";

export class Greeter {
    private readonly language: Language;

    public constructor(code: LanguageCode) {
        const found = LANGUAGES.find((language) => language.code === code);
        if (found === undefined) {
            throw new RangeError(`Unknown language: ${code}`);
        }
        this.language = found;
    }

    public greet(name: string = "World"): string {
        return `${this.language.salute}, ${name}!`;
    }

    public greetAll(names: readonly string[]): Map<string, string> {
        return new Map(names.map((name) => [name, this.greet(name)]));
    }
}
