package com.mindflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.mindflow.navigation.MindFlowNavGraph
import com.mindflow.ui.theme.MindFlowTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MindFlowTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MindFlowNavGraph()
                }
            }
        }
    }
}

