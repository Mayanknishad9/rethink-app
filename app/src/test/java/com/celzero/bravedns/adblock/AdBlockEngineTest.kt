package com.celzero.bravedns.adblock

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class AdBlockEngineTest {
    private lateinit var engine: AdBlockEngine

    @Before
    fun setUp() {
        engine = AdBlockEngine()
        engine.loadBlocklist(listOf("ads.example.com", "tracker.io", "doubleclick.net"))
        engine.setEnabled(true)
    }

    @Test
    fun blocksExactDomain() {
        assertTrue(engine.shouldBlock("ads.example.com"))
    }

    @Test
    fun blocksSubdomainOfListedDomain() {
        assertTrue(engine.shouldBlock("cdn.tracker.io"))
    }

    @Test
    fun allowsUnlistedDomain() {
        assertFalse(engine.shouldBlock("example.com"))
    }

    @Test
    fun disabledEngineAllowsAll() {
        engine.setEnabled(false)
        assertFalse(engine.shouldBlock("ads.example.com"))
    }

    @Test
    fun reportsBlocklistSize() {
        assertEquals(3, engine.blocklistSize())
    }
}
