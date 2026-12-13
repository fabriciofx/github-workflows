# SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
# SPDX-License-Identifier: MIT
"""Tests of the SSL certificates recreated by the workflow."""

from __future__ import annotations

import ssl
from pathlib import Path

import pytest

CERTIFICATES = Path(__file__).parent.parent / "certificates"


@pytest.mark.skipif(
    not (CERTIFICATES / "server.key").exists(),
    reason="SSL secrets were not provided to the workflow",
)
def test_loads_recreated_certificates() -> None:
    context = ssl.create_default_context(ssl.Purpose.CLIENT_AUTH)
    context.load_cert_chain(
        CERTIFICATES / "server.crt", CERTIFICATES / "server.key"
    )
    context.load_verify_locations(CERTIFICATES / "ca.crt")
    assert context.cert_store_stats()["x509"] > 0, "CA was not loaded"
