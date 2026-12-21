package com.cocbot.app

import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.opencv.android.OpenCVLoader

/**
 * Phase 0 placeholder. Proves the app installs and that OpenCV loads on the phone.
 * The floating bubble, screen capture and taps arrive in Phase 1.
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val openCvOk = OpenCVLoader.initLocal()
        setContentView(TextView(this).apply {
            gravity = Gravity.CENTER
            textSize = 18f
            text = PhaseZeroStatus.describe(
                versionName = BuildConfigInfo.versionName(this@MainActivity),
                openCvLoaded = openCvOk,
            )
        })
    }
}
