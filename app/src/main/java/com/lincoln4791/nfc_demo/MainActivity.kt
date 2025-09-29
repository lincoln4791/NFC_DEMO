package com.lincoln4791.nfc_demo

import android.nfc.NdefMessage
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.Ndef
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    var nfcAdapter: NfcAdapter? = null

    private val _receivedText = mutableStateOf("Waiting for NFC tap...")
    val receivedText: State<String> get() = _receivedText

    // Temporary storage for the message user wants to send
    private var messageToSend: String = "Hello Compose NFC!"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        setContent {
            NFCComposeUI(
                messageToSend = messageToSend,
                onMessageChange = { messageToSend = it },
                receivedText = receivedText.value
            )
        }
    }

    override fun onResume() {
        super.onResume()
        // Enable reader mode to detect NFC tags or devices
        nfcAdapter?.enableReaderMode(
            this,
            {
                tag -> onTagDiscovered(tag)
            },
            NfcAdapter.FLAG_READER_NFC_A or NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK,
            null
        )
    }

    override fun onPause() {
        super.onPause()
        nfcAdapter?.disableReaderMode(this)
    }

    private fun onTagDiscovered(tag: Tag) {
     /*   val ndef = Ndef.get(tag)
        ndef?.connect()
        val message: NdefMessage? = ndef?.ndefMessage
        message?.records?.firstOrNull()?.payload?.let {
            payload ->
            // Skip language code byte
            val text = String(payload, 3, payload.size - 3)
            _receivedText.value = text
        }
        ndef?.close()*/

        val tagId = tag.id.joinToString(":") { b -> "%02X".format(b) }
        Log.d("NFC", "Tag detected: $tagId")

        // Run Toast on UI thread
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(this, "Card Detected! ID: $tagId", Toast.LENGTH_SHORT).show()
        }

    }
}

@Composable
fun NFCComposeUI(
    messageToSend: String,
    onMessageChange: (String) -> Unit,
    receivedText: String
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "NFC Sender")
        BasicTextField(
            value = messageToSend,
            onValueChange = onMessageChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        Text(text = "NFC Receiver")
        Text(text = receivedText)
    }
}
