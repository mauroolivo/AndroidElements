package com.mauroolivo.androidelements

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mauroolivo.androidelements.ui.theme.AndroidElementsTheme

class MainActivity : ComponentActivity() {
    companion object {
        private const val TAG = "MainActivity"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidElementsTheme {
                MainScreen()
            }
        }
        // Log.v(TAG, "Verbose log message")
        Log.d(TAG, "onCreate called")
        // Log.i(TAG, "Informational log message")
        // Log.w(TAG, "Warning log message")
        // Log.e(TAG, "Error log message")
        // Log.wtf(TAG, "What a Terrible Failure log message")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart called")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "onSaveInstanceState called")
    }
}

@Composable
private fun MainScreen() {
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var fullName by rememberSaveable { mutableStateOf("") }
    var clickCount by rememberSaveable { mutableStateOf(0) }
    val context = LocalContext.current
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val windowInfo = LocalWindowInfo.current
    var initialFocusRequested by remember { mutableStateOf(false) }
    val welcomeIntent = Intent(context, WelcomeActivity::class.java)

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val returnedValue = result.data?.getStringExtra("value")
            Toast.makeText(context, "Returned value: $returnedValue", Toast.LENGTH_LONG).show()
        }
    }
    LaunchedEffect(windowInfo.isWindowFocused) {
        if (windowInfo.isWindowFocused && !initialFocusRequested) {
            focusRequester.requestFocus()
            initialFocusRequested = true
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.welcome_message),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = {
                    context.startActivity(Intent(context, SettingsActivity::class.java))
                }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_settings),
                        contentDescription = stringResource(R.string.settings)
                    )
                }
            }
            OutlinedTextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text(stringResource(R.string.first_name)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )
            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text(stringResource(R.string.last_name)) },
                modifier = Modifier.fillMaxWidth()
            )
//            if (fullName.isNotBlank()) {
//                Greeting(name = fullName)
//            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = {
                    if (firstName.isNotBlank() && lastName.isNotBlank()) {
                        fullName = "$firstName $lastName"
                        focusManager.clearFocus()
                        welcomeIntent.putExtra("fullName", fullName)
                        context.startActivity(welcomeIntent)
                    } else {
                        fullName = ""
                        val toast = Toast.makeText(
                            context,
                            R.string.error_message,
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }
                }) {
                    Text(text = stringResource(R.string.submit_button))
                }
                Button(onClick = {
                    firstName = ""
                    lastName = ""
                    fullName = ""
                }) {
                    Text(text = stringResource(R.string.reset_button))
                }
            }
            Button(onClick = {
                clickCount++
            }) {
                Text(text = stringResource(R.string.click_me_button, clickCount))
            }
            Button(onClick = {
                val resultIntent = Intent(context, ResultActivity::class.java)
                launcher.launch(resultIntent)
            }) {
                Text("YES, NO or MAYBE?")
            }
            Button(onClick = {
                val investIntent = Intent(context, InvestActivity::class.java)
                context.startActivity(investIntent)
            }) {
                Text("Invest")
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        style = MaterialTheme.typography.bodyLarge,
//        text = stringResource(R.string.greeting, name),
//        modifier = modifier
//    )
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidElementsTheme {
        MainScreen()
    }
}

@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun GreetingDarkPreview() {
    AndroidElementsTheme(darkTheme = true) {
        MainScreen()
    }
}