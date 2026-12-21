package com.cocbot.app

import android.content.Context

object PhaseZeroStatus {
    fun describe(versionName: String, openCvLoaded: Boolean): String =
        "CoC Bot $versionName\n\nPhase 0 build\nOpenCV: " + if (openCvLoaded) "loaded" else "FAILED to load"
}

object BuildConfigInfo {
    fun versionName(context: Context): String =
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
}
