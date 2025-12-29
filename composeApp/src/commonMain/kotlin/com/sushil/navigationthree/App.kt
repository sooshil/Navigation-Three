package com.sushil.navigationthree

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.sushil.navigationthree.navigation.Navigation
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Navigation()
    }
}