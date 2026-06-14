package com.dedoki.mangalist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dedoki.mangalist.navigation.MangaListNavGraph
import com.dedoki.mangalist.ui.theme.MangaListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MangaListTheme {
                MangaListNavGraph()
            }
        }
    }
}
