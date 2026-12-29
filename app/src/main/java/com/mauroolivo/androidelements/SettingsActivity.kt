package com.mauroolivo.androidelements

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mauroolivo.androidelements.ui.theme.AndroidElementsTheme
import com.mauroolivo.androidelements.ui.theme.HeaderTextStyle


class SettingsActivity: ComponentActivity() {
    val onConfirm = { finish() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidElementsTheme {
                SettingsScreen(onConfirm = onConfirm)
            }
        }
    }
}

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    onConfirm: () -> Unit = {}
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(start = 16.dp)
        ) {
            SettingsHeader()
            SettingsImage()
            SettingsCheckbox()
            SettingsSwitch()
            SettingsSlider()
            SettingsRadioButtons()
            SettingsAlertDialog(onConfirm = onConfirm)
        }
    }
}

@Composable
fun SettingsHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(
                id = R.string.settings
            ),
            style = HeaderTextStyle,
            modifier = Modifier.padding(end = 10.dp)
        )
        Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = stringResource(
                id = R.string.settings_icon_description
            ),
        )
    }
}

@Composable
fun SettingsImage() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(
                id = R.string.settings_profile_image
            ),
            fontSize = 18.sp,
        )
        Image(
            modifier = Modifier
                .padding(
                    end = 16.dp
                )
                .height(34.dp)
                .clickable {
/* Handle changing the profile image */
                },
            painter = painterResource(
                id = R.drawable.sunflower
            ),
            contentDescription = stringResource(
                id = R.string.settings_profile_image
            ),
        )
    }
}

@Composable
fun SettingsCheckbox() {
    var isChecked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(
                id = R.string.settings_consent
            ),
            fontSize = 18.sp,
        )
        Checkbox(
            // 14dp internal padding on the checkbox, so we need to add 2dp padding to align right margin
            modifier = Modifier.padding(end = 2.dp),
            checked = isChecked,
            onCheckedChange = { isChecked = it },
        )
    }
}

@Composable
fun SettingsSwitch() {
    var isChecked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(
                id = R.string.settings_mobile_data
            ),
            fontSize = 18.sp,
        )
        Switch(
            modifier = Modifier.padding(end = 16.dp),
            checked = isChecked,
            onCheckedChange = { isChecked = it },
        )
    }
}

@Composable
fun SettingsSlider() {
    val sliderState = rememberSliderState(value = 1f / 3f, steps = 2)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .padding(end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.padding(end = 16.dp),
            text = stringResource(
                id = R.string.settings_text_size
            ),
            fontSize = 18.sp,)
        Slider(
            state = sliderState,
            onValueChange = { sliderState.value = it }
        )
    }
}

@Composable
fun SettingsRadioButtons() {
    var selectedPaymentMethod by remember {
        mutableStateOf("PayPal")
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, end = 16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.payment_method),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        listOf("PayPal", "Credit Card", "Bank Transfer").forEach { paymentMethod ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 0.dp)
            ) {
                RadioButton(
                    selected = (selectedPaymentMethod ==
                            paymentMethod),
                    onClick = {
                        selectedPaymentMethod =
                            paymentMethod
                    },
                    colors = RadioButtonDefaults.colors()
                )
                Text(
                    text = paymentMethod, modifier =
                        Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
fun SettingsAlertDialog(onConfirm: () -> Unit) {
    var showDialog by remember { mutableStateOf(false) }
    Button(onClick = { showDialog = true }) {
        Text(text = stringResource(id = R.string.sign_out))
    }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(text = stringResource(id =
                R.string.alert_title)) },
            text = { Text(text = stringResource(id =
                R.string.alert_message)) },
            confirmButton = {
                Button(onClick = {
                    showDialog = false
                    onConfirm() }
                ) {
                    Text(text = stringResource(id = R.string.ok))
                }
            },
            dismissButton = {
                Button(onClick = { showDialog = false }) {
                    Text(text = stringResource(id =
                        R.string.cancel))
                }
            }
        )
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    AndroidElementsTheme {
        SettingsScreen()
    }
}