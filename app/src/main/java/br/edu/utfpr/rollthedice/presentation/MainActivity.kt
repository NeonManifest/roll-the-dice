package br.edu.utfpr.rollthedice.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import br.edu.utfpr.rollthedice.presentation.navigation.AppNavigation
import br.edu.utfpr.rollthedice.presentation.theme.RollTheDiceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RollTheDiceTheme {
                AppNavigation()
            }
        }
    }
}