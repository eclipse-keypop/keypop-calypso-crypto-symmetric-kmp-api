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

/**
 * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, SV Command Security
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SvCommandSecurityData)
 *
 * @since 0.2.0
 */
public data class SvCommandSecurityData(
    /**
     * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, SV Command Security Data,
     * row
     * `serialNumber`](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SvCommandSecurityData)
     *
     * @since 0.2.0
     */
    val serialNumber: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, SV Command Security Data,
     * row
     * `transactionNumber`](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SvCommandSecurityData)
     *
     * @since 0.2.0
     */
    val transactionNumber: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, SV Command Security Data,
     * row
     * `terminalChallenge`](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SvCommandSecurityData)
     *
     * @since 0.2.0
     */
    val terminalChallenge: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, SV Command Security Data,
     * row
     * `terminalSvMac`](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SvCommandSecurityData)
     *
     * @since 0.2.0
     */
    val terminalSvMac: ByteArray
) {

  /**
   * Declared explicitly because every property is a [ByteArray]: the equality a data class
   * generates compares arrays by identity, so two instances carrying the same bytes would not be
   * equal. Compared here on the contents of the arrays.
   *
   * @since 0.2.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is SvCommandSecurityData) return false
    return serialNumber.contentEquals(other.serialNumber) &&
        transactionNumber.contentEquals(other.transactionNumber) &&
        terminalChallenge.contentEquals(other.terminalChallenge) &&
        terminalSvMac.contentEquals(other.terminalSvMac)
  }

  /** @since 0.2.0 */
  override fun hashCode(): Int {
    var result = serialNumber.contentHashCode()
    result = 31 * result + transactionNumber.contentHashCode()
    result = 31 * result + terminalChallenge.contentHashCode()
    result = 31 * result + terminalSvMac.contentHashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals]: the generated one would print the identity
   * of each [ByteArray] rather than its contents. Rendered in uppercase hexadecimal, the form in
   * which such a value is read.
   *
   * @since 0.2.0
   */
  override fun toString(): String =
      "SvCommandSecurityData(" +
          "serialNumber=${serialNumber.toHexString(HexFormat.UpperCase)}" +
          ", transactionNumber=${transactionNumber.toHexString(HexFormat.UpperCase)}" +
          ", terminalChallenge=${terminalChallenge.toHexString(HexFormat.UpperCase)}" +
          ", terminalSvMac=${terminalSvMac.toHexString(HexFormat.UpperCase)})"
}
