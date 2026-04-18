package com.vpnpro.unblockproxy.dubaivpn.utils

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.widget.Toast
import com.vpnpro.unblockproxy.dubaivpn.R
import com.vpnpro.unblockproxy.dubaivpn.utils.Constant.Companion.EMAIL
import io.michaelrocks.paranoid.Obfuscate
import java.util.Locale


@Obfuscate
class Common {
    companion object {
        private const val logFlag = true

        fun log(tag: String = "", msg: String) {
            if (logFlag) {
                Log.e("Vpn_$tag", msg)
            }
        }

        fun toast(context: Context, msg: String) {
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }

        fun disableBackButton(view: View) {
            view.isFocusableInTouchMode = true
            view.requestFocus()
            view.setOnKeyListener { _, keyCode, _ ->
                return@setOnKeyListener keyCode == KeyEvent.KEYCODE_BACK
            }
        }

        fun contactUs(context: Context) {
            val intent = Intent(Intent.ACTION_SEND)
            val recipients = arrayOf(EMAIL)
            intent.putExtra(Intent.EXTRA_EMAIL, recipients)
            intent.putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.app_name))
            intent.putExtra(Intent.EXTRA_TEXT, "")
            intent.putExtra(Intent.EXTRA_CC, "")
            intent.type = "text/html"
            intent.setPackage("com.google.android.gm")
            context.startActivity(Intent.createChooser(intent, "Send mail"))
        }


        fun getDeviceName(): String {
            val manufacturer: String = Build.MANUFACTURER
            val model: String = Build.MODEL
            return if (model.lowercase(Locale.getDefault())
                    .startsWith(manufacturer.lowercase(Locale.getDefault()))
            ) {
                capitalize(model)
            } else {
                capitalize(manufacturer) + " " + model
            }
        }

        private fun capitalize(s: String?): String {
            if (s == null || s.isEmpty()) {
                return ""
            }
            val first = s[0]
            return if (Character.isUpperCase(first)) {
                s
            } else {
                first.uppercaseChar().toString() + s.substring(1)
            }
        }

        fun sendemail(context: Context) {
            val intent = Intent(Intent.ACTION_SEND)
            val recipients = arrayOf(EMAIL)
            intent.putExtra(Intent.EXTRA_EMAIL, recipients)
            intent.putExtra(
                Intent.EXTRA_SUBJECT,
                "Feedback for " + context.getString(R.string.app_name)
            )
            intent.putExtra(
                Intent.EXTRA_TEXT, """
     You can send problems or suggestions to us.
     VersionName:  ${Build.VERSION.RELEASE}
     VersionCode:  ${Build.MODEL}
     Device Brand/Model:   ${Build.MODEL}
     System Version
     """.trimIndent()
            )
            intent.putExtra(Intent.EXTRA_CC, "")
            intent.type = "text/html"
            intent.setPackage("com.google.android.gm")
            context.startActivity(Intent.createChooser(intent, "Send mail"))
        }

        fun rateUs(context: Context) {
            val intent = Intent(Intent.ACTION_SEND)
            val recipients = arrayOf(EMAIL)
            intent.putExtra(Intent.EXTRA_EMAIL, recipients)
            intent.putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.app_name))
            intent.putExtra(Intent.EXTRA_TEXT, "\"\"\"\n" +
                    "     You can send problems or suggestions to us.\n" +
                    "     VersionName:  ${Build.VERSION.RELEASE}\n" +
                    "     VersionCode:  ${Build.MODEL}\n" +
                    "     Device Brand/Model:   ${Build.MODEL}\n" +
                    "     System Version\n" +
                    "     \"\"\".trimIndent()")
            intent.putExtra(Intent.EXTRA_CC, "Feedback For Zebra VPN")
            intent.type = "text/html"
            intent.setPackage("com.google.android.gm")
            context.startActivity(Intent.createChooser(intent, "Send mail"))
        }
    }
}