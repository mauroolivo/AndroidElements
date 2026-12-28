package com.mauroolivo.androidelements

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mauroolivo.androidelements.ui.theme.AndroidElementsTheme

class SettingsActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidElementsTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    SettingsScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text("Settings Screen")
        // Header
//        SettingsHeader()
//
//        SettingsImage()
//
//        SettingsCheckbox()
//
//        SettingsSwitch()
//
//        SettingsSlider()
//
//        SettingsRadioButtons()
//
//        SettingsAlertDialog()
    }
}

//@Composable
//fun SettingsHeader() {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(vertical = 14.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = stringResource(
//                id = R.string.app_name
//            ),
//            style = HeaderTextStyle,
//            modifier = Modifier.padding(end = 10.dp)
//        )
//        Icon(
//            imageVector = Icons.Default.Settings,
//            contentDescription = stringResource(
//                id = R.string.settings_icon_description
//            ),
//        )
//    }
//}

@Preview
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}