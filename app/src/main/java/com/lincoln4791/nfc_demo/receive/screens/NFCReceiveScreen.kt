package com.lincoln4791.nfc_demo.receive.screens

import android.app.Activity
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.IsoDep
import android.nfc.tech.Ndef
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.os.postDelayed

@Composable
fun NFCReceiveScreen(
    receivedText: String,
    nfcAdapter: NfcAdapter?,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    DisposableEffect(Unit) {
        val activity = context as? Activity
/*        nfcAdapter?.enableReaderMode(
            context as Activity,
            {
                 tag: Tag ->
                    val ndef = Ndef.get(tag)
                    ndef?.connect()
                    val message = ndef?.ndefMessage
                    message?.records?.firstOrNull()?.payload?.let { payload ->
                        val text = String(payload, 3, payload.size - 3)
                        //_receivedText.value = text // update your state
                    }
                    ndef?.close()

            },
            NfcAdapter.FLAG_READER_NFC_A or NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK,
            null
        )*/

        val callback = { tag: Tag ->
            val isoDep = IsoDep.get(tag)
            if (isoDep != null) {
                try {
                    isoDep.connect()
                    val command = byteArrayOf(0x00) // Example command
                    val response = isoDep.transceive(command)
                    val text = response?.let { String(it, Charsets.UTF_8) } ?: "No data"
                    (context as Activity).runOnUiThread {
                        Toast.makeText(context, "data is -> $text", Toast.LENGTH_SHORT).show()
                        Log.d("tag","data is -> $text")
                    }
                    //receivedText.value = text
                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    isoDep.close()
                }
            } else {
                //receivedText.value = "Not an IsoDep tag"
                Toast.makeText(context,"data is -> exception", Toast.LENGTH_SHORT).show()
            }
        }

        activity?.let { act ->
            nfcAdapter?.enableReaderMode(
                act,
                callback,
                NfcAdapter.FLAG_READER_NFC_A or NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK,
                null
            )
        }

        onDispose {
            nfcAdapter?.disableReaderMode(context as Activity)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("NFC Receiver", style = MaterialTheme.typography.titleLarge)
        Text("Detected: $receivedText")
        Button(onClick = onNavigateBack) { Text("Back to Sender") }
    }
}

