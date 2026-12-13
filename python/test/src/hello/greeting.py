# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Languages and the greetings built from them."""

from __future__ import annotations

from dataclasses import dataclass


@dataclass(frozen=True)
class Language:
    """A language that knows how to salute."""

    code: str
    name: str
    salute: str


# fmt: off
#simian-off
LANGUAGES = (
    Language(
        code="de",
        name="German",
        salute="Hallo",
    ),
    Language(
        code="en",
        name="English",
        salute="Hello",
    ),
    Language(
        code="es",
        name="Spanish",
        salute="Hola",
    ),
    Language(
        code="pt",
        name="Portuguese",
        salute="Olá",
    ),
)
#simian-on
# fmt: on


def languages() -> dict[str, Language]:
    """Return the supported languages indexed by their codes."""
    return {language.code: language for language in LANGUAGES}


@dataclass(frozen=True)
class Greeting:
    """A greeting of a name in a language."""

    language: Language
    name: str = "World"

    @classmethod
    def of(cls, code: str, name: str = "World") -> Greeting:
        """Build a greeting from a language code."""
        known = languages()
        if code not in known:
            message = f"Unknown language: {code}"
            raise LookupError(message)
        return cls(known[code], name)

    def __str__(self) -> str:
        """Return the text of the greeting."""
        return f"{self.language.salute}, {self.name or 'World'}!"
