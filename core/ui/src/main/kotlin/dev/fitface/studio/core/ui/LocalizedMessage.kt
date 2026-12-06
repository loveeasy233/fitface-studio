package dev.fitface.studio.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import java.util.concurrent.ConcurrentHashMap

private val translators = ConcurrentHashMap<String, MessageTranslations>()

/** For application-generated status, refusals and legacy labels, never project names. */
@Composable
fun localizedMessage(message: String): String = rememberMessageTranslator()(message)

/** Hoist before LaunchedEffect so snackbar callbacks use the same resource locale as Compose. */
@Composable
fun rememberMessageTranslator(): (String) -> String {
    val locales = LocalConfiguration.current.locales.toLanguageTags()
    val resources = LocalContext.current.resources
    val translator = remember(locales) {
        translators.getOrPut(locales) {
            MessageTranslations(
                resources.getStringArray(R.array.ui_legacy_message_sources).toList(),
                resources.getStringArray(R.array.ui_legacy_messages).toList(),
            )
        }
    }
    return remember(translator) { { message: String -> translator.translate(message) } }
}
