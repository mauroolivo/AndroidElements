package com.mauroolivo.androidelements

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mauroolivo.androidelements.ui.theme.AndroidElementsTheme

class ResultActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidElementsTheme {
                ResultScreen()
            }
        }
    }
}
@Composable
fun ResultScreen() {
    val activity = LocalActivity.current
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    // Handle button click
                    activity?.setResult(RESULT_OK, Intent().apply {
                        putExtra("value", "YES")
                    })
                    activity?.finish()
                }
            ) {
                Text("YES")
            }
            Button(
                onClick = {
                    // Handle button click
                    activity?.setResult(RESULT_OK, Intent().apply {
                        putExtra("value", "NO")
                    })
                    activity?.finish()
                }
            ) {
                Text("NO")
            }
            Button(onClick = {
                // Handle button click
                activity?.setResult(RESULT_OK, Intent().apply {
                    putExtra("value", "MAYBE")
                })
                activity?.finish()
            }) {
                Text("MAYBE")
            }
        }
    }
}