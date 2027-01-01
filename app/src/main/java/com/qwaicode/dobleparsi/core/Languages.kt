/*
 * Arabic Dub V1.3.0 - live AI dubbing for Android
 *
 * Copyright (c) 2026 QW-AI-Code - https://github.com/QW-AI-Code
 * SPDX-FileCopyrightText: 2026 QW-AI-Code (github.com/QW-AI-Code)
 */
package com.qwaicode.dobleparsi.core

/** Supported dubbing target languages (Arabic default). */
data class DubLanguage(val code: String, val ar: String, val en: String)

object Languages {

    val ALL: List<DubLanguage> = listOf(
        DubLanguage("ar", "العربية", "Arabic"),
        DubLanguage("en", "الإنجليزية", "English"),
        DubLanguage("fa", "الفارسية", "Persian"),
        DubLanguage("tr", "التركية", "Turkish"),
        DubLanguage("az", "الأذربيجانية", "Azerbaijani"),
        DubLanguage("de", "الألمانية", "German"),
        DubLanguage("fr", "الفرنسية", "French"),
        DubLanguage("es", "الإسبانية", "Spanish"),
        DubLanguage("it", "الإيطالية", "Italian"),
        DubLanguage("ru", "الروسية", "Russian"),
        DubLanguage("hi", "الهندية", "Hindi"),
        DubLanguage("ur", "الأردية", "Urdu"),
        DubLanguage("zh-Hans", "الصينية (المبسطة)", "Chinese (Simplified)"),
        DubLanguage("ja", "اليابانية", "Japanese"),
        DubLanguage("ko", "الكورية", "Korean"),
        DubLanguage("pt-BR", "البرتغالية (البرازيل)", "Portuguese (Brazil)"),
        DubLanguage("nl", "الهولندية", "Dutch"),
        DubLanguage("sv", "السويدية", "Swedish"),
        DubLanguage("pl", "البولندية", "Polish"),
        DubLanguage("id", "الإندونيسية", "Indonesian"),
        DubLanguage("vi", "الفيتنامية", "Vietnamese"),
        DubLanguage("he", "العبرية", "Hebrew"),
        DubLanguage("el", "اليونانية", "Greek"),
        DubLanguage("th", "التايلاندية", "Thai"),
        DubLanguage("uk", "الأوكرانية", "Ukrainian"),
        DubLanguage("ro", "الرومانية", "Romanian"),
        DubLanguage("hu", "المجرية", "Hungarian"),
        DubLanguage("cs", "التشيكية", "Czech"),
        DubLanguage("bn", "البنغالية", "Bengali"),
        DubLanguage("ta", "التاميلية", "Tamil"),
        DubLanguage("sw", "السواحيلية", "Swahili")
    )

    /** Built-in Live models; the full, self-updating list lives in [LiveModels]. */
    val MODELS: List<String> = LiveModels.BUILT_IN

    /** English name, used in the interpreter instruction of dialogue models. */
    fun english(code: String): String = ALL.firstOrNull { it.code == code }?.en ?: code

    fun label(code: String, uiLang: String): String {
        val item = ALL.firstOrNull { it.code == code } ?: return code
        return if (uiLang == "en") item.en else item.ar
    }
}
