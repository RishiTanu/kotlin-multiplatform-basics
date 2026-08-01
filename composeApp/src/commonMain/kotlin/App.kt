
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinExperimentalAPI


@OptIn(KoinExperimentalAPI::class)
@Composable
@Preview
fun App(
    prefs: DataStore<Preferences>
) {

    val scope = rememberCoroutineScope()
    val counter by prefs.data
        .map {
        val counterKey = intPreferencesKey("counter")
        it[counterKey] ?: 0
    }.collectAsState(0)

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    scope.launch {
                        prefs.edit { dataStore ->
                            val counterKey = intPreferencesKey("counter")
                            dataStore[counterKey] = counter + 1
                        }
                    }
                }
            ){
                Text("Click to Increase No")
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(counter.toString())
        }
    }

}
/*@OptIn(KoinExperimentalAPI::class)
@Composable
@Preview
fun App(
    // batteryManager: BatteryManager,
    client: InsultCensorClient
) {
    MaterialTheme {

        var cersoredText by remember {
            mutableStateOf<String?>(null)
        }

        var unsortedText by remember {
            mutableStateOf<String>("")
        }
        var isLoading by remember {
            mutableStateOf(false)
        }

        var errorMsg by remember {
            mutableStateOf<NetworkError?>(null)
        }
        val scope = rememberCoroutineScope()

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            TextField(
                value = unsortedText,
                onValueChange = {
                    unsortedText = it
                },
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth(),
                placeholder = {
                    Text("Uncensored text")
                }


            )
            Button(onClick = {
                scope.launch {
                    isLoading = true
                    errorMsg = null

                    client.censorWords(unsortedText)
                        .onSuccess {
                            cersoredText = it
                        }
                        .onError {
                            errorMsg = it
                        }
                    isLoading = false
                }
            }){
                if(isLoading){
                    CircularProgressIndicator(
                        modifier = Modifier.size(15.dp), strokeWidth = 1.dp, color = Color.White
                    )
                }else{
                    Text("Censor!")
                }
            }
            cersoredText?.let {
                Text(it)
            }

            errorMsg?.let {
                Text(text = it.name, color = Color.Red)
            }
        }

        /*KoinContext {
            //val dbClient = koinInject<DBClient>()
            NavHost(
                navController = rememberNavController(),
                startDestination = "Home"
            ){
               composable(route = "Home"){
                   val viewModel = koinViewModel<MyViewModel>()
                   Box(
                     modifier = Modifier
                         .fillMaxSize(),
                       contentAlignment = Alignment.Center
                   ){
                       Text(viewModel.getHelloWorldString())
                   }
               }
            }
        }*/
    }
}*/

/*
Column (
modifier = Modifier.fillMaxSize(),
) {
    Text(
        text = stringResource(Res.string.hello_worlds)
    )
    Image(
        painterResource(Res.drawable.firstimg),
        null
    )
}*/