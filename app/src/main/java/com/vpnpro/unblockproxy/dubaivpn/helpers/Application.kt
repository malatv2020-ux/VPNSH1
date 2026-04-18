package com.vpnpro.unblockproxy.dubaivpn.helpers

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.multidex.MultiDex
import androidx.multidex.MultiDexApplication
import com.blongho.country_data.World
import com.facebook.ads.AudienceNetworkAds
import com.vpnpro.unblockproxy.dubaivpn.core.FragCache
import com.vpnpro.unblockproxy.dubaivpn.core.ProfileManager
import com.vpnpro.unblockproxy.dubaivpn.utils.Constant.Companion.InitOneSignal
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.initialization.InitializationStatus


class Application : MultiDexApplication() {
    var cpuABI: String? = null

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        MultiDex.install(this)
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
//        InitOneSignal(context)

        MobileAds.initialize(
            this
        ) { initializationStatus: InitializationStatus? -> }


        InitOneSignal(context)
        AudienceNetworkAds.buildInitSettings(context).initialize()
        val cpuABI: String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Build.SUPPORTED_ABIS[0]
        } else {
            Build.CPU_ABI
        }
        Log.e(Build.VERSION.SDK_INT.toString(), cpuABI)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && cpuABI == "arm64-v8a") {
                System.loadLibrary("openconnect_10")
            } else {
                System.loadLibrary("openconnect")
            }
            System.loadLibrary("stoken")
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
        ProfileManager.init(applicationContext)
        FragCache.init()

        World.init(context)
    }

    companion object {
        @SuppressLint("StaticFieldLeak")
        var context: Context? = null
    }
}