package com.example.recruitmenttest.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.recruitmenttest.ui.navigation.AppNavigation
import com.example.recruitmenttest.ui.theme.RecruitmentTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecruitmentTestTheme {
                AppNavigation()
            }
        }
    }
}
