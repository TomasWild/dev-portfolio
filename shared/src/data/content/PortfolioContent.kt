package dev.tomaswild.portfolio.data.content

import dev.tomaswild.portfolio.model.*
import dev.tomaswild.portfolio.resources.*

object PortfolioContent {
    const val BRAND_LOGO = "TW"

    val contactInfo = ContactInfo(
        email = "tomaswild.dev@gmail.com",
        phone = "+54 9 XX XXXX-XXXX",
        location = "Buenos Aires, Argentina",
    )

    val socialLinks: List<SocialLink> = listOf(
        SocialLink(
            label = "GitHub",
            url = "https://github.com/TomasWild",
            icon = Res.drawable.github,
        ),
        SocialLink(
            label = "LinkedIn",
            url = "https://www.linkedin.com/in/tomaswild/",
            icon = Res.drawable.linkedin,
        ),
        SocialLink(
            label = "Bluesky",
            url = "https://bsky.app/profile/tomaswild.bsky.social",
            icon = Res.drawable.bluesky,
        ),
    )

    val skills: List<Skill> = listOf(
        Skill(name = "Java", icon = Res.drawable.java),
        Skill(name = "Kotlin", icon = Res.drawable.kotlin),
        Skill(name = "Spring Boot", icon = Res.drawable.spring_boot),
        Skill(name = "Ktor", icon = Res.drawable.ktor),
        Skill(name = "Android", icon = Res.drawable.android),
        Skill(name = "Compose Multiplatform", icon = Res.drawable.compose_multiplatform),
    )

    val aboutHighlights: List<Highlight> = listOf(
        Highlight(
            value = Res.string.about_experience_value,
            label = Res.string.about_experience_label,
        ),
        Highlight(
            value = Res.string.about_specialization_value,
            label = Res.string.about_specialization_label,
        ),
        Highlight(
            value = Res.string.about_languages_value,
            label = Res.string.about_languages_label,
        ),
    )

    val experiences: List<ExperienceItem> = listOf(
        ExperienceItem(
            role = Res.string.experience_epam_role,
            companyName = Res.string.experience_epam_company,
            period = Res.string.experience_epam_period,
            description = Res.string.experience_epam_description,
            technologies = listOf("Kotlin", "Android", "Jetpack Compose"),
        ),
    )

    val projects: List<Project> = listOf(
        Project(
            title = Res.string.project_developer_portfolio_title,
            description = Res.string.project_developer_portfolio_description,
            image = Res.drawable.project_dev_portfolio,
            tags = listOf("Kotlin", "Compose Multiplatform"),
            repositoryUrl = "https://github.com/TomasWild/dev-portfolio",
            liveUrl = "https://tomaswild.github.io/dev-portfolio/",
        ),
    )

    fun cvFileName(language: AppLanguage): String? = when (language) {
        AppLanguage.ENGLISH -> "Tomas_Wild_CV_en.pdf"
        AppLanguage.SPANISH -> "Tomas_Wild_CV_es.pdf"
        AppLanguage.CHINESE -> null
    }
}
