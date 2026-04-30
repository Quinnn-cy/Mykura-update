package com.quincy.mykura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.quincy.mykura.navigation.AppNavHost
import com.quincy.mykura.ui.theme.MykuraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MykuraTheme {
                AppNavHost()
            }
        }
    }
}
