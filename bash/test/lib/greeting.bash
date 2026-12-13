#!/usr/bin/env bash

# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT

readonly GREETING_DEFAULT_NAME="World"

declare -A GREETING_SALUTES=(
  [en]="Hello"
  [es]="Hola"
  [pt]="Olá"
)

greeting_languages() {
  printf '%s\n' "${!GREETING_SALUTES[@]}" | sort
}

greeting_salute() {
  local language="$1"
  if [[ -v GREETING_SALUTES[${language}] ]]; then
    printf '%s' "${GREETING_SALUTES[${language}]}"
  else
    printf 'Unknown language: %s\n' "${language}" >&2
    return 1
  fi
}

greeting_message() {
  local language="$1"
  local name="${2:-${GREETING_DEFAULT_NAME}}"
  local salute
  salute="$(greeting_salute "${language}")" || return 1
  printf '%s, %s!\n' "${salute}" "${name}"
}

greeting_repeat() {
  local times="$1"
  shift
  local count
  for ((count = 1; count <= times; count++)); do
    greeting_message "$@"
  done
}
