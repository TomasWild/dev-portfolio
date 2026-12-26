package dev.tomaswild.portfolio.model

enum class AppLanguage(
    val code: String,
    val displayName: String,
) {
    ENGLISH(code = "en", displayName = "English"),
    SPANISH(code = "es", displayName = "Español"),
    CHINESE(code = "zh", displayName = "中文 - 简体"),
}
