package codes.chriskeenan.home.shared.port.runtime

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
public fun Uuid.Companion.parseOrNull(uuidString: String): Uuid? =
    try {
        parse(uuidString)
    } catch (_: IllegalArgumentException) {
        null
    }

@OptIn(ExperimentalUuidApi::class)
public fun Uuid.Companion.fromByteArrayOrNull(byteArray: ByteArray): Uuid? =
    try {
        Uuid.fromByteArray(byteArray)
    } catch (_: IllegalArgumentException) {
        null
    }