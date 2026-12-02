import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
expect fun NativeButton(
    onCLick: () -> Unit,
    modifire: Modifier = Modifier
)