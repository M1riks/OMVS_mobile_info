package com.example.sysmon

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("settings")

enum class Lang(val code: String) { RU("ru"), EN("en") }
enum class Palette(val id: String) { BLUE("blue"), GREEN("green"), VIOLET("violet") }

data class AppSettings(
    val lang: Lang = Lang.RU,
    val dark: Boolean = false,
    val palette: Palette = Palette.BLUE
)

class Settings(private val ctx: Context) {

    private val kLang = stringPreferencesKey("lang")
    private val kDark = booleanPreferencesKey("dark")
    private val kPalette = stringPreferencesKey("palette")

    val flow: Flow<AppSettings> = ctx.dataStore.data.map { p ->
        AppSettings(
            lang = Lang.entries.firstOrNull { it.code == p[kLang] } ?: Lang.RU,
            dark = p[kDark] ?: false,
            palette = Palette.entries.firstOrNull { it.id == p[kPalette] } ?: Palette.BLUE
        )
    }

    suspend fun setLang(v: Lang) = ctx.dataStore.edit { it[kLang] = v.code }
    suspend fun setDark(v: Boolean) = ctx.dataStore.edit { it[kDark] = v }
    suspend fun setPalette(v: Palette) = ctx.dataStore.edit { it[kPalette] = v.id }

    suspend fun reset() = ctx.dataStore.edit { it.clear() }
}