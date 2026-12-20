package com.example.idroid

import android.content.Context

object Prefs {
    private const val FILE = "idroid_prefs"
    private const val KEY_DOCK = "dock_packages"

    // Пакеты, реальные для vivo/iQOO (OriginOS и Funtouch OS).
    // В док попадут первые 4 найденных, несуществующие отфильтруются сами.
    private val DEFAULT_DOCK = listOf(
        "com.android.dialer",    // Телефон
        "com.android.mms",       // Сообщения
        "com.android.browser",   // Браузер vivo
        "com.vivo.browser",      // Браузер vivo (альтернативное имя)
        "com.android.chrome",    // Chrome
        "com.android.settings",  // Настройки
        "com.android.camera",    // Камера
        "com.vivo.gallery"       // Альбомы (Галерея)
    )

    fun getDock(context: Context): List<String> {
        val sp = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val saved = sp.getStringSet(KEY_DOCK, null)
        return saved?.toList() ?: DEFAULT_DOCK
    }

    fun setDock(context: Context, packages: List<String>) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit()
            .putStringSet(KEY_DOCK, packages.toSet())
            .apply()
    }
}
