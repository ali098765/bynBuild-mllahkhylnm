/*
 * Arabic Dub V1.3.0 - live AI dubbing for Android
 */
package com.qwaicode.dobleparsi.core

import java.util.Locale

/**
 * Locked to a single Live translate model: `gemini-3.5-live-translate-preview`.
 * Pure Kotlin so it stays unit-testable on the JVM.
 */
object LiveModels {

    const val TRANSLATE_DEFAULT = "gemini-3.5-live-translate-preview"

    /** Only model supported by this build. */
    val BUILT_IN: List<String> = listOf(TRANSLATE_DEFAULT)

    const val MAX_ID_LENGTH = 120

    private val VALID_ID = Regex("^[a-z0-9][a-z0-9._-]*$")
    private val VERSION = Regex("(?:^|-)(\\d+(?:\\.\\d+)?)(?=-|$)")
    private val EXCLUDED = Regex("embedding|robotics|computer-use|image-generation")

    enum class Mode { TRANSLATE, INTERPRET }

    fun normalize(raw: String?): String? {
        var id = raw?.trim().orEmpty()
        if (id.startsWith("models/")) id = id.removePrefix("models/")
        id = id.trim().lowercase(Locale.ROOT)
        if (id.isEmpty() || id.length > MAX_ID_LENGTH) return null
        if (!VALID_ID.matches(id)) return null
        return id
    }

    fun mode(model: String): Mode =
        if (model.lowercase(Locale.ROOT).contains("translate")) Mode.TRANSLATE else Mode.INTERPRET

    fun isTranslate(model: String): Boolean = mode(model) == Mode.TRANSLATE

    fun isLiveCandidate(name: String, methods: Collection<String>): Boolean {
        val id = normalize(name) ?: return false
        if (EXCLUDED.containsMatchIn(id)) return false
        return id == TRANSLATE_DEFAULT && methods.any { it.equals("bidiGenerateContent", ignoreCase = true) }
    }

    fun version(model: String): Double =
        VERSION.find(model)?.groupValues?.getOrNull(1)?.toDoubleOrNull() ?: 0.0

    fun sortNewestFirst(ids: Collection<String>): List<String> =
        ids.mapNotNull { normalize(it) }.distinct().filter { it == TRANSLATE_DEFAULT }

    /** Always returns only [TRANSLATE_DEFAULT]. */
    fun merge(discovered: Collection<String>, custom: Collection<String>, selected: String?): List<String> =
        BUILT_IN

    fun fresh(discovered: Collection<String>, known: Collection<String>): List<String> =
        emptyList()

    /** Always resolves to [TRANSLATE_DEFAULT]. */
    fun resolve(selected: String?): String = TRANSLATE_DEFAULT
}
