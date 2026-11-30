# Module Keypop Calypso Crypto Symmetric KMP API

Kotlin Multiplatform transcription of the **Terminal Calypso Crypto Symmetric API** specification proposed by
the [Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/)
open-source project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API is the contract through which the Calypso card extension delegates its symmetric-key cryptography to
a crypto module -- a SAM or any other implementation: opening and closing a secure session, ciphering a PIN,
computing the security data of a stored-value command. It declares no behaviour and carries no
platform-specific code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/#sec_class_diagram) gives
the overall picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-0.2` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Calypso Crypto Symmetric API](https://docs.terminal-api.calypsonet.org/calypso-crypto-symmetric/latest-0.2/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

Two packages, following the logical namespaces of the specification: `calypso.crypto.symmetric` holds the
constants and the two errors, `calypso.crypto.symmetric.spi` the contracts a crypto module implements and the
data it returns.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
