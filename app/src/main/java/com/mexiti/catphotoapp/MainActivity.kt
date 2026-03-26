package com.mexiti.catphotoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mexiti.catphotoapp.ui.ArtApp
import com.mexiti.catphotoapp.ui.theme.ArtArchiveTheme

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
