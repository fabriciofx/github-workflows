<!--
SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
SPDX-License-Identifier: MIT
-->
# User Guide

This guide exercises the Markdown lint workflow with the most common
Markdown elements.

## Installation

1. Clone the repository.
2. Enter the project directory.
3. Run the build:

   ```bash
   make build
   ```

## Configuration

The configuration file accepts the following keys:

| Key        | Type    | Default | Description                |
| ---------- | ------- | ------- | -------------------------- |
| `language` | string  | `en`    | Language of the greeting.  |
| `times`    | integer | `1`     | Number of greetings shown. |

> **Note:** unknown keys are ignored.

## Usage

- Run `hello.sh` to print a greeting.
  - Use `-l` to choose the language.
  - Use `-n` to choose the name.
- Read the [shell script guide](https://www.gnu.org/software/bash/manual/)
  for more details.

Some *emphasis*, some **strong text** and a footnote-like reference to the
[REUSE specification][reuse].

[reuse]: https://reuse.software/spec/
