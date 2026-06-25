package com.celzero.bravedns.adblock

/**
 * Ad Blocking Engine v2 - on-device domain and pattern matching.
 * Rebase target: integrate with DNS pipeline without remote lookups.
 */
class AdBlockEngine {
    private val blocklist = mutableSetOf<String>()
    private var enabled: Boolean = false

    fun isEnabled(): Boolean = enabled

    fun setEnabled(value: Boolean) {
        enabled = value
    }

    fun loadBlocklist(domains: Collection<String>) {
        blocklist.clear()
        blocklist.addAll(domains.map { it.lowercase() })
    }

    fun shouldBlock(domain: String): Boolean {
        if (!enabled) return false
        val normalized = domain.lowercase().trimEnd('.')
        if (blocklist.contains(normalized)) return true
        // suffix match: ads.example.com blocked if example.com is listed
        return blocklist.any { normalized == it || normalized.endsWith(".$it") }
    }

    fun blocklistSize(): Int = blocklist.size
}
