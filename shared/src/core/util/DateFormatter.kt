package core.util

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun String.toFormattedDate(
): String {
    return runCatching {
        val date = Instant.parse(this)
            .toLocalDateTime(TimeZone.UTC)

        val month = date.month.name
            .lowercase()
            .replaceFirstChar { it.uppercase() }

        return "$month ${date.day}, ${date.year}"
    }.getOrDefault(this)

}