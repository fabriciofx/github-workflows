# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Command line interface that prints greetings."""

from __future__ import annotations

import argparse
import sys
from typing import TYPE_CHECKING

from hello.greeting import Greeting, languages

if TYPE_CHECKING:
    from collections.abc import Sequence


def parser() -> argparse.ArgumentParser:
    """Build the parser of the command line arguments."""
    result = argparse.ArgumentParser(prog="hello")
    result.add_argument(
        "-l",
        "--language",
        default="en",
        choices=sorted(languages()),
        help="language of the greeting",
    )
    result.add_argument("names", nargs="*", default=["World"])
    return result


def main(args: Sequence[str] | None = None) -> int:
    """Print a greeting for each name and return the exit code."""
    options = parser().parse_args(args)
    for name in options.names:
        sys.stdout.write(f"{Greeting.of(options.language, name)}\n")
    return 0
