<?xml version="1.0" encoding="UTF-8"?>
<!--
SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
SPDX-License-Identifier: MIT
-->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:c="https://github.com/fabriciofx/github-workflows/catalog" xmlns="http://www.w3.org/1999/xhtml" version="1.0" exclude-result-prefixes="c">
  <xsl:output method="xml" indent="yes"/>
  <xsl:template match="/c:catalog">
    <html>
      <head>
        <title>Greetings</title>
      </head>
      <body>
        <ul>
          <xsl:apply-templates select="c:greeting"/>
        </ul>
      </body>
    </html>
  </xsl:template>
  <xsl:template match="c:greeting">
    <li>
      <xsl:if test="@default = 'true'">
        <xsl:attribute name="class">default</xsl:attribute>
      </xsl:if>
      <xsl:value-of select="concat(@language, ': ', c:text)"/>
    </li>
  </xsl:template>
</xsl:stylesheet>
