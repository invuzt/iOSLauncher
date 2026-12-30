package com.example.ioslauncher

data class AppItem(
    val label: String,
    val packageName: String,
    val icon: android.graphics.drawable.Drawable?,
    val launchIntent: android.content.Intent?
)
EOF