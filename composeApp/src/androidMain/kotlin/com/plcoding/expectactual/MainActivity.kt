package com.plcoding.expectactual

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import datastore.createDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var isChecking = true
        lifecycleScope.launch {
            delay(3000)
            isChecking = false
        }

        installSplashScreen().apply {
            setKeepOnScreenCondition {
                isChecking
            }
        }
        setContent {
            App(
               /* prefs = remember {
                    createDataStore(applicationContext)
                }*/
            )
            /*App(
                client = remember {
                    InsultCensorClient(createHttpClient(OkHttp.create()))
                }
            )*/
            /*App(
                batteryManager = remember {
                    BatteryManager(applicationContext)
                }
            )*/
        }
    }
}