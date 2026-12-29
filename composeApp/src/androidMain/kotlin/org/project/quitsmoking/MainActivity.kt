package org.project.quitsmoking

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.kmpbits.splash.SplashActivity

class MainActivity : SplashActivity() {
    override suspend fun isReady(): Boolean {
        return true
    }

    override fun onFinished() {
        setContent { App() }
    }

    override fun onPreCreate() {
        enableEdgeToEdge()
    }
}