import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import di.initKoin
import io.ktor.client.engine.darwin.Darwin
import networking.createHttpClient

fun MainViewController() = ComposeUIViewController(
    /*configure = {
        initKoin()
    }*/
) {

    /*App(batteryManager = remember {
        BatteryManager() }
    )*/

    App(
        client = remember {
            InsultCensorClient(createHttpClient(Darwin.create()))
        }
    )
}