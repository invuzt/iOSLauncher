package com.example.ioslauncher

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable

class AppRepository(private val context: Context) {
    private val pm: PackageManager = context.packageManager

    fun getInstalledApps(): List<AppItem> {
        val intent = Intent(Intent.ACTION_MAIN, null)
        intent.addCategory(Intent.CATEGORY_LAUNCHER)

        return pm.queryIntentActivities(intent, 0)
            .mapNotNull { resolveInfo ->
                val label = resolveInfo.loadLabel(pm)?.toString() ?: resolveInfo.activityInfo?.name ?: "?"
                val packageName = resolveInfo.activityInfo?.applicationInfo?.packageName ?: ""
                val drawable: Drawable? = try {
                    resolveInfo.loadIcon(pm)
                } catch (e: Exception) {
                    null
                }
                val launchIntent = pm.getLaunchIntentForPackage(packageName)

                AppItem(label, packageName, drawable, launchIntent)
            }
            .sortedBy { it.label.lowercase() }
    }

    fun launch(app: AppItem) {
        app.launchIntent?.let { context.startActivity(it) }
    }

    fun uninstall(app: AppItem) {
        val intent = Intent(Intent.ACTION_DELETE)
        intent.data = android.net.Uri.parse("package:${app.packageName}")
        context.startActivity(intent)
    }
}
EOF