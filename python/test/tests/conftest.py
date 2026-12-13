# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Shared fixtures of the greeting tests."""

from __future__ import annotations

import pytest

from hello import Language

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


@pytest.fixture(params=LANGUAGES, ids=lambda language: language.code)
def language(request: pytest.FixtureRequest) -> Language:
    """Provide each expected language in turn."""
    return request.param
