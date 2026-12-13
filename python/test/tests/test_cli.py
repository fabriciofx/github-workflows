# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Tests of the command line interface."""

from __future__ import annotations

import pytest

from hello.cli import main


def test_prints_one_greeting_per_name(
    capsys: pytest.CaptureFixture[str],
) -> None:
    main(["--language", "pt", "Ana", "Bia"])
    assert capsys.readouterr().out == "Olá, Ana!\nOlá, Bia!\n", (
        "Command line does not greet every name"
    )


def test_greets_world_without_arguments(
    capsys: pytest.CaptureFixture[str],
) -> None:
    main([])
    assert capsys.readouterr().out == "Hello, World!\n", (
        "Command line does not greet the world by default"
    )


def test_cannot_accept_unknown_language() -> None:
    with pytest.raises(SystemExit) as error:
        main(["--language", "xx"])
    assert error.value.code == 2, "Command line accepts unknown language"
