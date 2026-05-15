package com.example.jc_listapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.jc_listapp.ui.theme.JC_ListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JC_ListAppTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                ) { innerPadding ->
                    MainView(Modifier
                        .fillMaxWidth()
                        .padding(innerPadding), onSelectItem = { food ->
                            Toast.makeText(
                                this,
                                "Comida: ${food.name}",
                                Toast.LENGTH_SHORT)
                                .show()
                        }
                    )
                }
            }
        }
    }
}