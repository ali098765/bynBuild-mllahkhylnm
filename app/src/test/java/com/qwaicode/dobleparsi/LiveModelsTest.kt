/*
 * Arabic Dub V1.3.0 - JVM unit tests
 */
package com.qwaicode.dobleparsi

import com.qwaicode.dobleparsi.core.LiveModels
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LiveModelsTest {

    @Test
    fun onlyTranslatePreviewIsBuiltIn() {
        assertEquals(listOf(LiveModels.TRANSLATE_DEFAULT), LiveModels.BUILT_IN)
        assertEquals("gemini-3.5-live-translate-preview", LiveModels.TRANSLATE_DEFAULT)
    }

    @Test
    fun idsAreNormalisedAndValidated() {
        assertEquals("gemini-4-live", LiveModels.normalize("  models/Gemini-4-Live "))
        assertNull(LiveModels.normalize(""))
        assertNull(LiveModels.normalize(null))
        assertNull(LiveModels.normalize("gemini 4"))
        assertNull(LiveModels.normalize("../etc"))
        assertNull(LiveModels.normalize("a/b"))
        assertNull(LiveModels.normalize("x".repeat(LiveModels.MAX_ID_LENGTH + 1)))
    }

    @Test
    fun modeFollowsTheModelFamily() {
        assertEquals(LiveModels.Mode.TRANSLATE, LiveModels.mode("gemini-3.5-live-translate-preview"))
        assertEquals(LiveModels.Mode.INTERPRET, LiveModels.mode("gemini-4-live"))
        assertTrue(LiveModels.isTranslate("future-live-translate"))
    }

    @Test
    fun onlyLockedTranslateModelIsCandidate() {
        assertTrue(LiveModels.isLiveCandidate("models/gemini-3.5-live-translate-preview", listOf("bidiGenerateContent")))
        assertFalse(LiveModels.isLiveCandidate("models/gemini-4-live", listOf("bidiGenerateContent")))
        assertFalse(LiveModels.isLiveCandidate("models/gemini-2.5-flash", listOf("generateContent")))
        assertFalse(LiveModels.isLiveCandidate("models/gemini-embedding-001", listOf("bidiGenerateContent")))
    }

    @Test
    fun mergeAndResolveStayLockedToDefault() {
        val merged = LiveModels.merge(
            discovered = listOf("gemini-5-live", "gemini-4-live"),
            custom = listOf("my-model", "bad id"),
            selected = "other-model"
        )
        assertEquals(listOf(LiveModels.TRANSLATE_DEFAULT), merged)
        assertTrue(LiveModels.fresh(listOf("gemini-5-live"), emptyList()).isEmpty())
        assertEquals(LiveModels.TRANSLATE_DEFAULT, LiveModels.resolve(null))
        assertEquals(LiveModels.TRANSLATE_DEFAULT, LiveModels.resolve("models/gemini-4-live"))
    }
}
