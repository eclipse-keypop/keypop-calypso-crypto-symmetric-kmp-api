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

import org.eclipse.keypop.calypso.crypto.symmetric.SymmetricCryptoException
import org.eclipse.keypop.calypso.crypto.symmetric.SymmetricCryptoIOException

/**
 * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Symmetric Crypto Card
 * Transaction Manager
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SymmetricCryptoCardTransactionManagerSpi)
 *
 * @since 0.2.0
 */
public interface SymmetricCryptoCardTransactionManagerSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Init Terminal Secure
   * Session
   * Context](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_initTerminalSecureSessionContext)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun initTerminalSecureSessionContext(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Init Terminal Session
   * MAC](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_initTerminalSessionMac)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun initTerminalSessionMac(openSecureSessionDataOut: ByteArray, kif: Byte, kvc: Byte)

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Update Terminal Session
   * MAC](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_updateTerminalSessionMac)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun updateTerminalSessionMac(cardApdu: ByteArray): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Generate Terminal Session
   * MAC](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_generateTerminalSessionMac)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun generateTerminalSessionMac(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Activate
   * Encryption](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_activateEncryption)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun activateEncryption()

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Deactivate
   * Encryption](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_deactivateEncryption)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun deactivateEncryption()

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Is Card Session MAC
   * Valid](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_isCardSessionMacValid)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun isCardSessionMacValid(cardSessionMac: ByteArray): Boolean

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Compute SV Command Security
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_computeSvCommandSecurityData)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun computeSvCommandSecurityData(
      svGetRequest: ByteArray,
      svGetResponse: ByteArray,
      svCommandPartialRequest: ByteArray
  ): SvCommandSecurityData

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Is Card SV MAC
   * Valid](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_isCardSvMacValid)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun isCardSvMacValid(cardSvMac: ByteArray): Boolean

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Cipher PIN For
   * Presentation](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_cipherPinForPresentation)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun cipherPinForPresentation(
      cardChallenge: ByteArray,
      pin: ByteArray,
      kif: Byte,
      kvc: Byte
  ): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Cipher PIN For
   * Modification](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_cipherPinForModification)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun cipherPinForModification(
      cardChallenge: ByteArray,
      currentPin: ByteArray,
      newPin: ByteArray,
      kif: Byte,
      kvc: Byte
  ): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Generate Ciphered Card
   * Key](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_generateCipheredCardKey)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun generateCipheredCardKey(
      cardChallenge: ByteArray,
      issuerKeyKif: Byte,
      issuerKeyKvc: Byte,
      targetKeyKif: Byte,
      targetKeyKvc: Byte
  ): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2,
   * Synchronize](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_synchronize)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun synchronize()

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Finalize Terminal Session
   * MAC](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerSpi_finalizeTerminalSessionMac)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun finalizeTerminalSessionMac(): ByteArray
}
