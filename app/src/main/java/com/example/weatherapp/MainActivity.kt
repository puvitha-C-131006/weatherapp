package com.example.weatherapp

//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.weatherapp.ui.theme.WeatherAppTheme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            WeatherAppTheme {
//                Scaffold { paddingValues ->
//                    WeatherScreen(
//                        modifier = Modifier.padding(paddingValues)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun WeatherScreen(
//    modifier: Modifier = Modifier,
//    viewModel: WeatherViewModel = viewModel()
//) {
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Text(
//            text = stringResource(id = R.string.city_name),
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(
//            text = viewModel.temperature.value,
//            style = MaterialTheme.typography.displayMedium
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(
//            onClick = { viewModel.refreshWeather() },
//            enabled = !viewModel.isLoading.value
//        ) {
//            Text(text = stringResource(id = R.string.refresh))
//        }
//    }
//}
//
//
//import android.Manifest
//import android.app.Activity
//import android.content.pm.PackageManager
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.unit.dp
//import androidx.core.app.ActivityCompat
//import androidx.core.content.ContextCompat
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.ViewModelProvider
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.weatherapp.data.local.WeatherPreferences
//import com.example.weatherapp.ui.theme.WeatherAppTheme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            WeatherAppTheme {
//                Scaffold { paddingValues ->
//                    WeatherScreen(
//                        modifier = Modifier.padding(paddingValues)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun WeatherScreen(
//    modifier: Modifier = Modifier
//) {
//    val context = LocalContext.current
//    val activity = context as Activity
//
//    // ✅ ViewModel with Context + DataStore
//    val viewModel: WeatherViewModel = viewModel(
//        factory = object : ViewModelProvider.Factory {
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                return WeatherViewModel(
//                    context = context,
//                    preferences = WeatherPreferences(context)
//                ) as T
//            }
//        }
//    )
//
//    // ✅ Track location permission
//    var hasLocationPermission by remember {
//        mutableStateOf(
//            ContextCompat.checkSelfPermission(
//                context,
//                Manifest.permission.ACCESS_FINE_LOCATION
//            ) == PackageManager.PERMISSION_GRANTED
//        )
//    }
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Text(
//            text = viewModel.cityName.value,
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(
//            text = viewModel.temperature.value,
//            style = MaterialTheme.typography.displayMedium
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//        if (viewModel.lastUpdated.value.isNotEmpty()) {
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                text = viewModel.lastUpdated.value,
//                style = MaterialTheme.typography.bodySmall
//            )
//        }
//        Button(
//            onClick = {
//                if (hasLocationPermission) {
//                    viewModel.refreshWeatherWithCurrentLocation()
//                } else {
//                    ActivityCompat.requestPermissions(
//                        activity,
//                        arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
//                        100
//                    )
//                }
//            },
//            enabled = !viewModel.isLoading.value
//        ) {
//            Text(text = stringResource(id = R.string.refresh))
//        }
//
//        if (viewModel.isLoading.value) {
//            Spacer(modifier = Modifier.height(24.dp))
//            CircularProgressIndicator(
//                modifier = Modifier.size(40.dp),
//                strokeWidth = 4.dp
//            )
//        }
//        if (viewModel.permissionDenied.value) {
//            Text(
//                text = "Location permission denied.\nPlease enable it in Settings.",
//                color = MaterialTheme.colorScheme.error,
//                style = MaterialTheme.typography.bodyMedium
//            )
//
//            Spacer(modifier = Modifier.height(12.dp))
//        }
//    }
//}

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.data.local.WeatherPreferences
import com.example.weatherapp.ui.theme.WeatherAppTheme
import androidx.activity.compose.rememberLauncherForActivityResult
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppTheme {
                Scaffold {
                    WeatherScreen(Modifier.padding(it))
                }
            }
        }
    }
}

@Composable
fun WeatherScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val viewModel: WeatherViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return WeatherViewModel(
                    context,
                    WeatherPreferences(context)
                ) as T
            }
        }
    )

    // ✅ Proper permission launcher
    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                viewModel.refreshWeatherWithCurrentLocation()
            } else {
                viewModel.permissionDenied.value = true
            }
        }

    // ✅ Auto load ONCE when app opens
    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(viewModel.cityName.value, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(viewModel.temperature.value, style = MaterialTheme.typography.displayMedium)

        if (viewModel.lastUpdated.value.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(viewModel.lastUpdated.value, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            },
            enabled = !viewModel.isLoading.value
        ) {
            Text("Refresh")
        }

        if (viewModel.isLoading.value) {
            Spacer(modifier = Modifier.height(24.dp))
            CircularProgressIndicator()
        }

        if (viewModel.permissionDenied.value) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Location permission required.\nEnable it from Settings.",
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}