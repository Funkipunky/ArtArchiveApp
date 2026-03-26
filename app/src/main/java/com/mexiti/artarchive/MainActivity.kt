package com.mexiti.artarchive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mexiti.artarchive.ui.ArtApp
import com.mexiti.artarchive.ui.theme.ArtArchiveTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtArchiveTheme {
                ArtApp()
            }
        }
    }
}
