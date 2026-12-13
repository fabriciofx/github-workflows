// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

"use strict";

const { findLanguage } = require("./languages");

class Greeter {
  #language;

  constructor(code) {
    this.#language = findLanguage(code);
  }

  greet(name = "World") {
    return `${this.#language.salute}, ${name}!`;
  }

  async greetAll(names) {
    const greetings = await Promise.all(
      names.map(async (name) => this.greet(name)),
    );
    return greetings.join("\n");
  }
}

module.exports = { Greeter };
