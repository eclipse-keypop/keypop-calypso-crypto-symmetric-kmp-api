/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.calypso.crypto.symmetric.spi

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The equality is declared by hand because every property is a [ByteArray]; these cases are exactly
 * what the generated one would get wrong.
 */
internal class SvCommandSecurityDataTest {

  private fun data(mac: ByteArray) =
      SvCommandSecurityData(
          serialNumber = byteArrayOf(1, 2, 3, 4),
          transactionNumber = byteArrayOf(5, 6, 7),
          terminalChallenge = byteArrayOf(8, 9),
          terminalSvMac = mac)

  @Test
  fun comparesTheContentOfEveryProperty() {
    assertEquals(data(byteArrayOf(10, 11)), data(byteArrayOf(10, 11)))
    assertEquals(data(byteArrayOf(10, 11)).hashCode(), data(byteArrayOf(10, 11)).hashCode())
  }

  @Test
  fun separatesDifferentContents() {
    assertNotEquals(data(byteArrayOf(10, 11)), data(byteArrayOf(10, 12)))
  }

  @Test
  fun printsEveryPropertyInHexadecimal() {
    val rendered = data(byteArrayOf(0x0A, 0x0B)).toString()
    assertTrue(rendered.contains("serialNumber=01020304"), rendered)
    assertTrue(rendered.contains("terminalSvMac=0A0B"), rendered)
  }
}
