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

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Calypso Crypto Symmetric API 0.2, Internal Symmetric Crypto
 * Communication](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#type_InternalSymmetricCryptoCommunication)
 *
 * @since 0.2.0
 */
public open class InternalSymmetricCryptoCommunicationException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : RuntimeException(message, cause)
