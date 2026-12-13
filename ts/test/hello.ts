// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

import { Greeter } from "./src/greeter.ts";
import { isLanguageCode, LANGUAGES } from "./src/language.ts";

function helloWorld(args: readonly string[]): number {
    const [code = "en", ...names] = args;
    if (!isLanguageCode(code)) {
        const codes = LANGUAGES.map((language) => language.code).join(", ");
        console.error(`Unknown language: ${code} (use one of ${codes})`);
        return 1;
    }
    const greetings = new Greeter(code).greetAll(
        names.length > 0 ? names : ["World"],
    );
    for (const [name, greeting] of greetings) {
        console.log(`${name.padEnd(8)} ${greeting}`);
    }
    return 0;
}

process.exitCode = helloWorld(process.argv.slice(2));
