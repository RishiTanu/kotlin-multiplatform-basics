import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import datastore.createDataStore
import io.ktor.client.engine.darwin.Darwin
import networking.createHttpClient

fun MainViewController() = ComposeUIViewController {
    App(
        /*prefs = remember {
            createDataStore()
        }*/
    )
}

/*
fun MainViewController() = ComposeUIViewController(

  configure = {
        initKoin()
    }

) {
    App(batteryManager = remember {
        BatteryManager() }
    )
    App(
        client = remember {
            InsultCensorClient(createHttpClient(Darwin.create()))
        }
    )
    App(
        prefs = remember {
            createDataStore()
        }
    )
}*/
