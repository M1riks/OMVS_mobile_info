package com.example.sysmon

object Strings {
    private val map = mapOf(
        Lang.RU to mapOf(
            "tab.summary" to "Сводка",
            "tab.stress" to "Тест",
            "tab.settings" to "Настройки",
            "dash.title" to "Мониторинг системы",
            "dash.ram" to "Память",
            "dash.storage" to "Накопитель",
            "dash.uptime" to "Время работы",
            "stress.title" to "Нагрузочный тест",
            "stress.start" to "Запустить",
            "stress.running" to "Выполняется...",
            "stress.result" to "Результат",
            "stress.ops" to "Операций",
            "stress.ms" to "Время, мс",
            "stress.score" to "Оценка",
            "set.lang" to "Язык",
            "set.theme" to "Тёмная тема",
            "set.palette" to "Палитра",
            "set.reset" to "Сбросить настройки"
        ),
        Lang.EN to mapOf(
            "tab.summary" to "Summary",
            "tab.stress" to "Stress",
            "tab.settings" to "Settings",
            "dash.title" to "System monitor",
            "dash.ram" to "Memory",
            "dash.storage" to "Storage",
            "dash.uptime" to "Uptime",
            "stress.title" to "Stress test",
            "stress.start" to "Start",
            "stress.running" to "Running...",
            "stress.result" to "Result",
            "stress.ops" to "Ops",
            "stress.ms" to "Time, ms",
            "stress.score" to "Score",
            "set.lang" to "Language",
            "set.theme" to "Dark theme",
            "set.palette" to "Palette",
            "set.reset" to "Reset settings"
        )
    )

    fun t(lang: Lang, key: String): String = map[lang]?.get(key) ?: key
}