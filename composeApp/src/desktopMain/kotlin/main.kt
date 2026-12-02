import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import datastore.DATA_STORE_FILE_NAME
import datastore.createDataStore
import di.initKoin
import io.ktor.client.engine.okhttp.OkHttp
import networking.createHttpClient

fun main()  {
    var prefs  = createDataStore {
        DATA_STORE_FILE_NAME
    }
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "ExpectActual",
        ) {
           App(
              /// prefs = prefs
           )
        }
    }
}


/*
fun main()  {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "ExpectActual",
        ) {
             App(
                 batteryManager = remember { BatteryManager() }
             )
            App(
                client = remember {
                    InsultCensorClient(createHttpClient(OkHttp.create()))
                }
            )

        }
    }
}
 */