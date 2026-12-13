# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT

PYTHON=python3
PIP=pip
RUFF=ruff
PYTEST=pytest
ACTIVATE=. .venv/bin/activate

.PHONY: install test check format clean

install:
	$(PYTHON) -m venv .venv
	$(ACTIVATE) && $(PIP) install -r requirements.txt
	$(ACTIVATE) && $(PIP) install -e .

test:
	$(ACTIVATE) && $(PYTEST)

check:
	$(ACTIVATE) && $(RUFF) check .

format:
	$(ACTIVATE) && $(RUFF) format .

clean:
	rm -rf .venv dist *.egg-info
	find . -type d -name "*.pyc" -exec rm -r {} +
	find . -type d -name "__pycache__" -exec rm -r {} +
	find . -type d -name ".ruff_cache" -exec rm -r {} +
	find . -type d -name ".pytest_cache" -exec rm -r {} +
