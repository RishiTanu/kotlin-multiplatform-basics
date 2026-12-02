import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun NativeButton(onCLick: () -> Unit, modifire: Modifier) {
    Button(
        onClick = onCLick,
        modifier = modifire
    ) {
        Text("Android Button")
    }
}