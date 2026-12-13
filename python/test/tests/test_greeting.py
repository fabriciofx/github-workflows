# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Tests of the greetings."""

from __future__ import annotations

import dataclasses

import pytest

from hello import Greeting, Language, languages


def test_knows_every_expected_language(language: Language) -> None:
    assert languages()[language.code] == language, "Language is unknown"


def test_greets_name_with_language_salute(language: Language) -> None:
    assert str(Greeting.of(language.code, "Ana")) == (
        f"{language.salute}, Ana!"
    ), "Greeting does not use the language salute"


@pytest.mark.parametrize("name", ["", "World"])
def test_greets_world_when_name_is_missing(name: str) -> None:
    assert str(Greeting.of("en", name)) == "Hello, World!", (
        "Greeting does not fall back to World"
    )


@pytest.mark.parametrize("code", ["", "EN", "xx", "pt-BR"])
def test_cannot_greet_in_unknown_language(code: str) -> None:
    with pytest.raises(LookupError, match="Unknown language"):
        Greeting.of(code)


def test_cannot_change_a_greeting() -> None:
    with pytest.raises(dataclasses.FrozenInstanceError):
        Greeting.of("es").name = "Bia"  # type: ignore[misc]
