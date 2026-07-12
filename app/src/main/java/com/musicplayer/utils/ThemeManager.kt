package com.musicplayer.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate

class ThemeManager(private val context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)

    enum class AppTheme {
        LIGHT, DARK, SYSTEM
    }

    enum class AccentColor {
        BLUE(0xFF2196F3.toInt()),
        RED(0xFFE74C3C.toInt()),
        GREEN(0xFF4CAF50.toInt()),
        PURPLE(0xFF9C27B0.toInt()),
        ORANGE(0xFFFF9800.toInt()),
        PINK(0xFFE91E63.toInt()),
        CYAN(0xFF00BCD4.toInt()),
        AMBER(0xFFFFC107.toInt())
    }

    fun setTheme(theme: AppTheme) {
        when (theme) {
            AppTheme.LIGHT -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            AppTheme.DARK -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            AppTheme.SYSTEM -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
        preferences.edit().putString("theme", theme.name).apply()
    }

    fun getTheme(): AppTheme {
        val theme = preferences.getString("theme", AppTheme.SYSTEM.name) ?: AppTheme.SYSTEM.name
        return AppTheme.valueOf(theme)
    }

    fun setAccentColor(color: AccentColor) {
        preferences.edit().putString("accent_color", color.name).apply()
    }

    fun getAccentColor(): AccentColor {
        val color = preferences.getString("accent_color", AccentColor.BLUE.name) ?: AccentColor.BLUE.name
        return AccentColor.valueOf(color)
    }

    fun getAccentColorValue(): Int {
        return getAccentColor().value
    }

    fun setEdgeColor(color: AccentColor) {
        preferences.edit().putString("edge_color", color.name).apply()
    }

    fun getEdgeColor(): AccentColor {
        val color = preferences.getString("edge_color", AccentColor.BLUE.name) ?: AccentColor.BLUE.name
        return AccentColor.valueOf(color)
    }

    fun getEdgeColorValue(): Int {
        return getEdgeColor().value
    }
}
