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
package org.eclipse.keypop.calypso.crypto.symmetric

import kotlin.test.Test
import kotlin.test.assertTrue

/**
 * That [SymmetricCryptoApiProperties.VERSION] states `spec.apiVersion` is verified by the
 * `checkSpecConsistency` Gradle task. What the build cannot see, and this test covers, is the shape
 * of the value.
 */
internal class SymmetricCryptoApiPropertiesTest {

  @Test
  fun version_isADottedDecimalMajorMinor() {
    assertTrue(
        Regex("^[0-9]+[.][0-9]+$").matches(SymmetricCryptoApiProperties.VERSION),
        "VERSION must be a dotted decimal of the form MAJOR.MINOR, " +
            "was " +
            SymmetricCryptoApiProperties.VERSION)
  }
}
