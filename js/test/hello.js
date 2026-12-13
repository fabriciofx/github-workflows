// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

"use strict";

const { Greeter } = require("./src/greeter");
const { fallbackSalute, languageNames } = require("./src/fallback");

async function main([code = "en", ...names]) {
  try {
    const greeter = new Greeter(code);
    console.log(await greeter.greetAll(names.length > 0 ? names : ["World"]));
  } catch (error) {
    console.error(error.message);
    console.error(`Falling back to: ${fallbackSalute(code)}`);
    console.error(["Languages:", ...languageNames()].join("\n  "));
    process.exitCode = 1;
  }
}

main(process.argv.slice(2));
