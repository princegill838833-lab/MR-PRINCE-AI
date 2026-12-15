package com.princeai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.princeai.app.navigation.AppNav
import com.princeai.app.ui.theme.PrinceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PrinceTheme { AppNav() } }
    }
}
