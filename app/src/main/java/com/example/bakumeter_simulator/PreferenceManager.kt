package com.example.bakumeter_simulator

import android.content.Context
import android.content.SharedPreferences
import com.example.bakumeter_simulator.ui.theme.BakuganAttribute

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("bakumeter_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_ATTRIBUTE = "selected_attribute"
        private const val KEY_CARDS_PREFIX = "selected_cards_"
        private const val KEY_DECK_NAME_PREFIX = "deck_name_"
        private const val KEY_ACTIVE_DECK = "active_deck_index"
        private const val KEY_FAVORITES = "favorite_cards"
        private const val KEY_THEME = "app_theme" // 0: Auto, 1: Light, 2: Dark
        private const val KEY_LANGUAGE = "app_language" // 0: PT, 1: EN
        private const val KEY_ANIMATIONS = "app_animations" // true: On, false: Off
    }

    fun saveAttribute(attribute: BakuganAttribute) {
        prefs.edit().putString(KEY_ATTRIBUTE, attribute.name).apply()
    }

    fun getAttribute(): BakuganAttribute {
        val name = prefs.getString(KEY_ATTRIBUTE, BakuganAttribute.PYRUS.name)
        return try {
            BakuganAttribute.valueOf(name ?: BakuganAttribute.PYRUS.name)
        } catch (e: Exception) {
            BakuganAttribute.PYRUS
        }
    }

    fun saveSelectedCards(deckIndex: Int, cardIds: List<String?>) {
        val idsString = cardIds.joinToString(",") { it ?: "null" }
        prefs.edit().putString("$KEY_CARDS_PREFIX$deckIndex", idsString).apply()
    }

    fun getSelectedCardIds(deckIndex: Int): List<String?> {
        val idsString = prefs.getString("$KEY_CARDS_PREFIX$deckIndex", "null,null,null") ?: "null,null,null"
        return idsString.split(",").map { if (it == "null") null else it }
    }

    fun saveDeckName(deckIndex: Int, name: String) {
        prefs.edit().putString("$KEY_DECK_NAME_PREFIX$deckIndex", name).apply()
    }

    fun getDeckName(deckIndex: Int): String {
        return prefs.getString("$KEY_DECK_NAME_PREFIX$deckIndex", "DECK ${deckIndex + 1}") ?: "DECK ${deckIndex + 1}"
    }

    fun saveActiveDeckIndex(index: Int) {
        prefs.edit().putInt(KEY_ACTIVE_DECK, index).apply()
    }

    fun getActiveDeckIndex(): Int = prefs.getInt(KEY_ACTIVE_DECK, 0)

    fun saveFavorites(favoriteIds: Set<String>) {
        prefs.edit().putStringSet(KEY_FAVORITES, favoriteIds).apply()
    }

    fun getFavorites(): Set<String> = prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()

    fun saveTheme(theme: Int) {
        prefs.edit().putInt(KEY_THEME, theme).apply()
    }

    fun getTheme(): Int = prefs.getInt(KEY_THEME, 0)

    fun saveLanguage(lang: Int) {
        prefs.edit().putInt(KEY_LANGUAGE, lang).apply()
    }

    fun getLanguage(): Int = prefs.getInt(KEY_LANGUAGE, 0)

    fun saveAnimationsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_ANIMATIONS, enabled).apply()
    }

    fun areAnimationsEnabled(): Boolean = prefs.getBoolean(KEY_ANIMATIONS, true)
}
