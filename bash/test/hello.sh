#!/usr/bin/env bash

# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT

set -euo pipefail

# shellcheck source=SCRIPTDIR/lib/greeting.bash
source "$(dirname "${BASH_SOURCE[0]}")/lib/greeting.bash"

cleanup() {
  rm -rf "${WORKDIR:-}"
}

usage() {
  cat << USAGE
Usage: ${0##*/} [-l language] [-n name] [-t times] [-h]

Prints a greeting in one of the supported languages:
$(greeting_languages | sed 's/^/  - /')
USAGE
}

main() {
  local language="en"
  local name="World"
  local times=1
  local option
  while getopts ":l:n:t:h" option; do
    case "${option}" in
      l) language="${OPTARG}" ;;
      n) name="${OPTARG}" ;;
      t) times="${OPTARG}" ;;
      h)
        usage
        return 0
        ;;
      :)
        printf 'Option -%s requires an argument\n' "${OPTARG}" >&2
        return 2
        ;;
      *)
        usage >&2
        return 2
        ;;
    esac
  done
  if ! [[ "${times}" =~ ^[1-9][0-9]*$ ]]; then
    printf 'Invalid number of times: %s\n' "${times}" >&2
    return 2
  fi
  WORKDIR="$(mktemp -d)"
  trap cleanup EXIT
  greeting_repeat "${times}" "${language}" "${name}" > "${WORKDIR}/greetings.txt"
  local lines=()
  mapfile -t lines < "${WORKDIR}/greetings.txt"
  printf '%s\n' "${lines[@]}"
  printf 'Printed %d greeting(s)\n' "${#lines[@]}"
}

main "$@"
