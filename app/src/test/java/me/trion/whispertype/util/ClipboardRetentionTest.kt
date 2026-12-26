package me.trion.whispertype.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ClipboardRetentionTest {
    @Test
    fun `until cleared keeps items forever`() {
        assertNull(clipboardMaxAgeMs(Prefs.CLIPBOARD_FOREVER, 7))
    }

    @Test
    fun `off keeps nothing`() {
        assertEquals(0L, clipboardMaxAgeMs(Prefs.CLIPBOARD_OFF, 7))
    }

    @Test
    fun `days are kept as chosen and clamped to 1 to 365`() {
        val day = 24L * 3_600_000L
        assertEquals(3 * day, clipboardMaxAgeMs(Prefs.CLIPBOARD_DAYS, 3))
        assertEquals(1 * day, clipboardMaxAgeMs(Prefs.CLIPBOARD_DAYS, 0))
        assertEquals(365 * day, clipboardMaxAgeMs(Prefs.CLIPBOARD_DAYS, 9999))
    }

    @Test
    fun `an hour is an hour`() {
        assertEquals(3_600_000L, clipboardMaxAgeMs(Prefs.CLIPBOARD_HOUR, 7))
    }

    @Test
    fun `history is kept for an hour unless another choice was saved`() {
        assertEquals(Prefs.CLIPBOARD_HOUR, savedClipboardHistory(null))
        assertEquals(Prefs.CLIPBOARD_HOUR, savedClipboardHistory("unknown"))
        Prefs.CLIPBOARD_OPTIONS.forEach { assertEquals(it, savedClipboardHistory(it)) }
    }

    @Test
    fun `keep 1 day from older fork versions still means days`() {
        assertEquals(Prefs.CLIPBOARD_DAYS, savedClipboardHistory(Prefs.CLIPBOARD_ONE_DAY))
    }
}
