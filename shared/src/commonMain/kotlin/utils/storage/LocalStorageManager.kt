package utils.storage

import com.russhwolf.settings.Settings
import data.model.local.FavoriteItem
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

class LocalStorageManager(
    private val settings: Settings,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) {
    private val json = Json { ignoreUnknownKeys = true }

    companion object {
        private const val FAVORITES_KEY = "favorites_list"
        private const val THEME_MODE_KEY = "theme_mode"
    }

    suspend fun saveFavorites(favorites: List<FavoriteItem>) = withContext(dispatcher) {
        val serializer = ListSerializer(FavoriteItem.serializer())
        settings.putString(key = FAVORITES_KEY, value = json.encodeToString(serializer, favorites))
    }

    suspend fun getFavorites(): List<FavoriteItem> = withContext(dispatcher) {
        try {
            val serializer = ListSerializer(FavoriteItem.serializer())
            json.decodeFromString(serializer, settings.getString(FAVORITES_KEY, "[]"))
        } catch (_: Exception) {
            emptyList()
        }
    }

    suspend fun getThemeMode(): String? = withContext(dispatcher) {
        settings.getStringOrNull(THEME_MODE_KEY)
    }

    suspend fun saveThemeMode(mode: String) = withContext(dispatcher) {
        settings.putString(THEME_MODE_KEY, mode)
    }
}