import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitViewController

@Composable
actual fun NativeButton(onCLick: () -> Unit, modifire: Modifier) {
    UIKitViewController(
        modifier = modifire,
        factory = {

        }
    )
}