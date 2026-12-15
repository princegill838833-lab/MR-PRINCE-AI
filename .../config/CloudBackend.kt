package com.princeai.app.config

/** Firebase baad me isi interface ke piche judega. */
interface CloudBackend {
    val isAvailable: Boolean
}

object NoCloudBackend : CloudBackend {
    override val isAvailable: Boolean = false
}
