package com.lincoln4791.nfc_demo

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun NFCAppContent() {
    var messageToSend by remember { mutableStateOf("Hello from Compose!") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {

        Text(text = "NFC Sender")

        BasicTextField(
            value = messageToSend,
            onValueChange = { messageToSend = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        Button(onClick = {
            // Update NDEF message dynamically
            @SuppressLint("ContextCastToActivity")
            @Composable
            fun Example() {
                val activity = LocalContext.current as? MainActivity
                activity?.let {
                    // Safe: you can now access MainActivity members
                    val nfcAdapter = it.nfcAdapter
                }
            }
        }) {
            Text("Set Message to Send")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "NFC Receiver")
        //Text(text = MainActivity.receivedText.value)
    }
}
