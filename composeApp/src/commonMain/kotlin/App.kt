import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dependencies.DBClient
import dependencies.MyViewModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import expectactual.composeapp.generated.resources.Res
import expectactual.composeapp.generated.resources.compose_multiplatform
import expectactual.composeapp.generated.resources.firstimg
import expectactual.composeapp.generated.resources.hello_worlds
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.KoinContext
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI
import util.NetworkError
import util.onError
import util.onSuccess

@OptIn(KoinExperimentalAPI::class)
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
}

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
