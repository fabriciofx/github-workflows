// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

"use strict";

//simian-off
const LANGUAGES = Object.freeze([
  { code: "de", name: "German", salute: "Hallo" },
  { code: "en", name: "English", salute: "Hello" },
  { code: "es", name: "Spanish", salute: "Hola" },
  { code: "fr", name: "French", salute: "Bonjour" },
  { code: "it", name: "Italian", salute: "Ciao" },
  { code: "pt", name: "Portuguese", salute: "Olá" },
]);

function findLanguage(code) {
  const language = LANGUAGES.find((entry) => entry.code === code);
  if (language === undefined) {
    throw new RangeError(`Unknown language: ${code}`);
  }
  return language;
}

function languageCodes() {
  return LANGUAGES.map((entry) => entry.code);
}

function languageNames() {
  return LANGUAGES.map((entry) => `${entry.code}: ${entry.name}`);
}
//simian-on

function fallbackSalute(code) {
  try {
    return findLanguage(code).salute;
  } catch (error) {
    if (error instanceof RangeError) {
      return findLanguage("en").salute;
    }
    throw error;
  }
}

module.exports = { fallbackSalute, languageCodes, languageNames };
