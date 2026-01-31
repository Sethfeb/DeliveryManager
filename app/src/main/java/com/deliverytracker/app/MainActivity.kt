package com.deliverytracker.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.deliverytracker.app.data.DatabaseProvider
import com.deliverytracker.app.repository.DeliveryRepository
import com.deliverytracker.app.ui.MainScreen
import com.deliverytracker.app.ui.theme.DeliveryTrackerTheme
import com.deliverytracker.app.viewmodel.MainViewModel
import com.deliverytracker.app.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = DatabaseProvider.get(this)
        val repo = DeliveryRepository(db.deliveryDao())
        val viewModel = ViewModelProvider(this, MainViewModelFactory(repo))[MainViewModel::class.java]
        setContent {
            DeliveryTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModel = viewModel)
                }
            }
        }
    }
}
