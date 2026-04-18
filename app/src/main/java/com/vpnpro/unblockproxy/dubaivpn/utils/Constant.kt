package com.vpnpro.unblockproxy.dubaivpn.utils

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.view.WindowManager
import androidx.core.content.ContextCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.vpnpro.unblockproxy.dubaivpn.R
import com.vpnpro.unblockproxy.dubaivpn.model.api_modelparse
import com.vpnpro.unblockproxy.dubaivpn.model.apimodel
import com.google.gson.Gson
import com.onesignal.OneSignal
import io.michaelrocks.paranoid.Obfuscate
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.net.NetworkInterface
import java.net.SocketException
import java.util.Collections


@Obfuscate
class Constant {


    companion object {

        var RUN = false
        const val ONESIGNAL_APP_ID = "9b6a9187-0f4c-4f95-8665-4fe2b5e96a45"
        const val EMAIL = "dadytechnology@gmail.com"
        const val PRIVACY = "https://emiratesvpnuae.blogspot.com/2023/08/privacy-policy.html"
        const val TEST_DEVICE_ID_0 = "7D4189C95680C91815F7CF69CB8A59D4"
        const val IS_FIRST_TIME_CONSTANT = "IsFirstTimeLaunch"

        //About
        var Website = "https://google.com"
        var Contact = "+971 58 852 4480"


        fun isJSONValid(test: String?): Boolean {
            try {
                test?.let { JSONObject(it) }
            } catch (ex: JSONException) {
                try {
                    JSONArray(test)
                } catch (ex1: JSONException) {
                    return false
                }
            }
            return true
        }

         fun InitOneSignal(context: Context?) {
            OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE)
            OneSignal.initWithContext(context!!)
            OneSignal.setAppId(ONESIGNAL_APP_ID)
        }

        fun vpnConnection(): Boolean {
            var iface = ""
            try {
                Collections.list(NetworkInterface.getNetworkInterfaces())
                    .forEach { networkInterface ->
                        if (networkInterface.isUp) iface = networkInterface.name
                        if (iface.contains("tun") || iface.contains("ppp") || iface.contains("pptp")) {
                            return true
                        }
                    }
            } catch (e1: SocketException) {
                e1.printStackTrace()
            }
            return false
        }

        fun isNetworkAvailable(context: Context?): Boolean {
            if (context != null) {
                val connectivityManager =
                    context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
                val activeNetworkInfo = connectivityManager.activeNetworkInfo
                return activeNetworkInfo != null && activeNetworkInfo.isConnected
            }
            return false
        }
    }
}