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
 * Transaction Manager Factory
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_SymmetricCryptoCardTransactionManagerFactorySpi)
 *
 * @since 0.2.0
 */
public interface SymmetricCryptoCardTransactionManagerFactorySpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Is Extended Mode
   * Supported](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerFactorySpi_isExtendedModeSupported)
   *
   * @since 0.2.0
   */
  public fun isExtendedModeSupported(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Get Max Supported Card APDU
   * Length](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerFactorySpi_getMaxSupportedCardApduLength)
   *
   * @since 0.2.0
   */
  public fun getMaxSupportedCardApduLength(): Int

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Pre Init Terminal Session
   * Context](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerFactorySpi_preInitTerminalSessionContext)
   *
   * @throws SymmetricCryptoException
   * @throws SymmetricCryptoIOException
   * @since 0.2.0
   */
  @Throws(SymmetricCryptoException::class, SymmetricCryptoIOException::class)
  public fun preInitTerminalSessionContext()

  /**
   * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Create Card Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#op_SymmetricCryptoCardTransactionManagerFactorySpi_createCardTransactionManager)
   *
   * @since 0.2.0
   */
  public fun createCardTransactionManager(
      cardKeyDiversifier: ByteArray,
      shouldUseExtendedMode: Boolean,
      exchangedApdus: MutableList<ByteArray>
  ): SymmetricCryptoCardTransactionManagerSpi
}
