import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.ui.tooling.preview.Preview


data class City(
    val name: String,
    val timeZone: TimeZone
)

@Composable
@Preview
fun App() {
    MaterialTheme {
        val cities = remember {
            listOf(
                City("Berlin", TimeZone.of("Europe/Berlin")),
                City("London", TimeZone.of("Europe/London")),
                City("New York", TimeZone.of("America/New_York")),
                City("Los Angeles", TimeZone.of("America/Los_Angeles")),
                City("Tokyo", TimeZone.of("Asia/Tokyo")),
                City("Sydney", TimeZone.of("Australia/Sydney  ")),
            )
        }

        var cityTimes by remember {
            mutableStateOf(
                listOf<Pair<City, LocalDateTime>>()
            )
        }

        LaunchedEffect(true){
            while (true){
                cityTimes = cities.map {
                    val now = Clock.System.now()
                    it to now.toLocalDateTime((it.timeZone))
                }
                delay(1000L)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(cityTimes) { (city, datetime) ->
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){

                    Text(
                        text = city.name,
                       fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = datetime.format(
                            LocalDateTime.Format {
                                hour()
                                char(':')
                                minute()
                                char(':')
                                second()
                            }
                        ),
                            fontSize = 30.sp
                        )

                        Text(
                            text = datetime.format(
                                LocalDateTime.Format {
                                    dayOfMonth()
                                    char('/')
                                    monthNumber()
                                    char('/')
                                    year()
                                }
                            ),
                            fontSize = 16.sp,
                            textAlign = TextAlign.End
                        )
                    }
                }
            }
        }
    }

}


/*
@Composable
@Preview
fun App() {

    val factory = rememberPermissionsControllerFactory()
    val controller = remember(factory) {
        factory.createPermissionsController()
    }

    BindEffect(controller)

    val viewModel = viewModel {
        PermissionsViewModel(controller)
    }
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (viewModel.state) {
            PermissionState.Granted -> {
                Text("Record audio permission granted!")
            }

            PermissionState.DeniedAlways -> {
                Text("Permission was permanently declined.")
                Button(onClick = {
                    controller.openAppSettings()
                }) {
                    Text("Open app settings")
                }
            }

            else -> {
                Button(
                    onClick = {
                        viewModel.provideOrRequestRecordAudioPermission()
                    }
                ) {
                    Text("Request permission")
                }
            }
        }
    }

}
*/

/*@OptIn(KoinExperimentalAPI::class)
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

}*/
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