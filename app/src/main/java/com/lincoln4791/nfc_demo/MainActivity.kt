package com.lincoln4791.nfc_demo

import android.content.Context
import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.Ndef
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Button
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.findNavController
import com.lincoln4791.nfc_demo.receive.screens.NFCReceiveScreen
import com.lincoln4791.nfc_demo.send.CardEmulatorService
import com.lincoln4791.nfc_demo.send.screens.NFCSendScreen

class MainActivity : ComponentActivity() {

    var nfcAdapter: NfcAdapter? = null

    private val _receivedText = mutableStateOf("Waiting for NFC tap...")
    val receivedText: State<String> get() = _receivedText

    // Temporary storage for the message user wants to send
    private var messageToSend: String = "Hello Compose NFC!"
    var currentScreen by mutableStateOf("send")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "send") {
                composable("send") {
                    NFCSendScreen(
                        messageToSend = messageToSend,
                        onMessageChange = { messageToSend = it },
                        onNavigateToReceive = { navController.navigate("receive") },
                        onSend = {
                            currentScreen = "receive"
                            sendNfcMessage(this@MainActivity)
                        }
                    )
                }
                composable("receive") {
                    NFCReceiveScreen(
                        receivedText = receivedText.value,
                        onNavigateBack = {
                            currentScreen = "sent"
                            navController.popBackStack()
                        },
                        nfcAdapter = nfcAdapter
                    )
                }
            }
        }
    }

    // Send
    private fun sendNfcMessage(context: Context) {
        //val context = LocalContext.current
        val cardService = context.getSystemService(CardEmulatorService::class.java)
        cardService?.messageToSend = "Hello Receiver!"
    }

    override fun onPause() {
        super.onPause()
        nfcAdapter?.disableReaderMode(this)
    }

    private fun onTagDiscovered(tag: Tag) {
/*        val ndef = Ndef.get(tag)
        ndef?.connect()
        val message: NdefMessage? = ndef?.ndefMessage
        message?.records?.firstOrNull()?.payload?.let {
            payload ->
            // Skip language code bytepc power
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
