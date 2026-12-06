package dev.fitface.studio.core.ui

/**
 * Presents legacy model/format/transport messages without adding Android to those layers.
 * Only known, whole messages match. Captured names, identifiers and numbers remain verbatim;
 * {0!} explicitly marks a nested application message, rather than user-supplied content.
 * New UI copy should use ordinary string resources directly.
 */
internal class MessageTranslations(sources: List<String>, targets: List<String>) {
    private data class Template(val pattern: Regex, val target: String)
    private val exact: Map<String, String>
    private val templates: List<Template>

    init {
        require(sources.size == targets.size) { "Message translation arrays must match" }
        require(sources.distinct().size == sources.size) { "Message sources must be unique" }
        val pairs = sources.zip(targets)
        exact = pairs.filter { !Token.containsMatchIn(it.first) }.toMap()
        templates = pairs.filter { Token.containsMatchIn(it.first) }.map { (source, target) ->
            val pattern = buildString {
                append("\\A")
                var end = 0
                Token.findAll(source).forEach { token ->
                    append(Regex.escape(source.substring(end, token.range.first)))
                    append("(.*?)")
                    end = token.range.last + 1
                }
                append(Regex.escape(source.substring(end)))
                append("\\z")
            }
            Template(Regex(pattern, RegexOption.DOT_MATCHES_ALL), target)
        }
    }

    fun translate(message: String): String = translate(message, 0)

    private fun translate(message: String, depth: Int): String {
        exact[message]?.let { return it }
        for ((pattern, target) in templates) {
            val match = pattern.matchEntire(message) ?: continue
            return TargetToken.replace(target) { token ->
                val value = match.groupValues[token.groupValues[1].toInt() + 1]
                if (token.groupValues[2] == "!" && depth < 3) translate(value, depth + 1) else value
            }
        }
        // External data and technical diagnostics must never be guessed or rewritten.
        return message
    }

    private companion object {
        // Android uses ICU rather than the desktop JVM regex engine. Both literal
        // braces must be escaped, including the closing one, before the first UI loads.
        val Token = Regex("\\{(\\d+)\\}")
        val TargetToken = Regex("\\{(\\d+)(!?)\\}")
    }
}
