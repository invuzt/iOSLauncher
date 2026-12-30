package com.example.ioslauncher

import android.content.Context
import android.content.SharedPreferences

class HideManager(private val context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ios_launcher_prefs", Context.MODE_PRIVATE)

    fun isHidden(packageName: String): Boolean {
        return prefs.getBoolean("hidden_$packageName", false)
    }

    fun setHidden(packageName: String, hidden: Boolean) {
        prefs.edit().putBoolean("hidden_$packageName", hidden).apply()
    }

    fun toggleHidden(packageName: String) {
        setHidden(packageName, !isHidden(packageName))
    }
}
EOF
echo done