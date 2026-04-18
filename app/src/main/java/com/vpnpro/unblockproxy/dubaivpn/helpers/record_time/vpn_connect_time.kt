package com.vpnpro.unblockproxy.dubaivpn.services.record_time

import android.annotation.SuppressLint
import android.app.Service
import android.content.Intent
import android.os.IBinder
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.TimeZone
import java.util.concurrent.TimeUnit

class vpn_connect_time : Service() {
    override fun onCreate() {
        super.onCreate()
        @SuppressLint("SimpleDateFormat") val dateFormat = SimpleDateFormat("MM/dd/yyyy")
        dateFormat.timeZone = TimeZone.getTimeZone("UTC")
        start_time = Calendar.getInstance().time
    }

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    companion object {
        @JvmField var start_time: Date? = null
        @JvmField var end_time: Date? = null
        @JvmField var timer_value: String? = null

        fun getTimer_value(): String? {
            @SuppressLint("SimpleDateFormat") val dateFormat = SimpleDateFormat("MM/dd/yyyy")
            dateFormat.timeZone = TimeZone.getTimeZone("UTC")
            end_time = Calendar.getInstance().time
            if (start_time != null && end_time != null) {
                val difference = end_time!!.time - start_time!!.time
                var seconds = TimeUnit.MILLISECONDS.toSeconds(difference)
                var minutes = TimeUnit.MILLISECONDS.toMinutes(difference)
                val hours = TimeUnit.MILLISECONDS.toHours(difference)
                if (seconds >= 60) {
                    seconds %= 60
                }
                if (minutes >= 60) {
                    minutes %= 60
                }

                timer_value =
                    formatTime(hours) + "h" + ":" + formatTime(minutes) + "m" + ":" + formatTime(
                        seconds
                    ) + "s"
            }
            return timer_value
        }

        fun formatTime(value: Long): String {
            return if (value.toString().isEmpty()) "00" else if (value.toString().length == 1) "0$value" else if (value.toString().length == 2) value.toString() else "00"
        }
    }
}