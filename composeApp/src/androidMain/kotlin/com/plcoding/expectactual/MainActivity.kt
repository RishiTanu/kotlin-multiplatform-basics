package com.plcoding.expectactual

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import datastore.createDataStore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            App(
                prefs = remember {
                    createDataStore(applicationContext)
                }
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