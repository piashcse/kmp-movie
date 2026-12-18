package utils

import androidx.compose.ui.platform.UriHandler

/** Opens [url] while ignoring unsupported or malformed URLs instead of crashing the screen. */
fun UriHandler.openUriSafely(url: String) {
    try {
        openUri(url)
    } catch (_: Exception) {
        // The platform has no handler for this URI; nothing actionable to show here.
    }
}
