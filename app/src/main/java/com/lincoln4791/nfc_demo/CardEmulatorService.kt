// CardEmulatorService.kt
package com.lincoln4791.nfc_demo.send

import android.nfc.cardemulation.HostApduService
import android.os.Bundle

class CardEmulatorService : HostApduService() {

    var messageToSend: String = "Hello Receiver!"

    // AID for your service
    private val SAMPLE_AID = "F0010203040506"
    private val SELECT_APDU_HEADER = byteArrayOf(0x00.toByte(), 0xA4.toByte(), 0x04.toByte(), 0x00.toByte())

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null) return byteArrayOf(0x6F.toByte(), 0x00.toByte()) // unknown

        // Check SELECT AID command
        val selectCommand = SELECT_APDU_HEADER + hexStringToByteArray(SAMPLE_AID)
        if (commandApdu.contentEquals(selectCommand)) {
            return messageToSend.toByteArray(Charsets.UTF_8) // Send your string
        }

        return byteArrayOf(0x6F.toByte(), 0x00.toByte())
    }

    override fun onDeactivated(reason: Int) {}

    private fun hexStringToByteArray(s: String): ByteArray {
        val len = s.length
        val data = ByteArray(len / 2)
        var i = 0
        while (i < len) {
            data[i / 2] = ((Character.digit(s[i], 16) shl 4) + Character.digit(s[i + 1], 16)).toByte()
            i += 2
        }
        return data
    }
}
