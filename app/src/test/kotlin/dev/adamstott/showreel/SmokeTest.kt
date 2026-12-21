package dev.adamstott.showreel

import org.junit.Assert.assertEquals
import org.junit.Test

/** Keeps the unit test task wired up in CI until real tests land. */
class SmokeTest {
    @Test
    fun buildConfigIsGenerated() {
        assertEquals("dev.adamstott.showreel", BuildConfig.APPLICATION_ID.removeSuffix(".debug"))
    }
}
