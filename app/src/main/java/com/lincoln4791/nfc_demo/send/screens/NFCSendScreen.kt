package com.lincoln4791.nfc_demo.send.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NFCSendScreen(
    messageToSend: String,
    onMessageChange: (String) -> Unit,
    onNavigateToReceive: () -> Unit,
    onSend: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("NFC Sender", style = MaterialTheme.typography.titleLarge)

        BasicTextField(
            value = messageToSend,
            onValueChange = onMessageChange,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )

        Button(onClick = onSend) { Text("Send to Tag") }
        Button(onClick = onNavigateToReceive) { Text("Go to Receiver Screen") }
    }
}

