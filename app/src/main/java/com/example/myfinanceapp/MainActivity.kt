package com.example.myfinanceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.myfinanceapp.navigation.AppNavHost
import com.example.myfinanceapp.ui.ViewModel.MainViewModel
import com.example.myfinanceapp.ui.intro.IntroScreen
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val mainViewModel: MainViewModel by viewModels()

        setContent {
            MyFinanceAppTheme {
                val navHostController = rememberNavController()
                var showIntroScreen by rememberSaveable { mutableStateOf(true) }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets.navigationBars
                ) { innerPadding ->
                    if (showIntroScreen) {
                        IntroScreen(
                            onClick = { showIntroScreen = false },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        AppNavHost(
                            navHostController = navHostController,
                            mainViewModel = mainViewModel,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
