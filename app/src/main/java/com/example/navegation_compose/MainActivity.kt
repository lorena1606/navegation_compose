package com.example.navegation_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.navegation_compose.ui.navHost.Navegation
import com.example.navegation_compose.ui.theme.Navegation_composeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navegation_composeTheme {
                Navegation()
            }
        }
    }
}


@Composable
fun Caja(){
    Card (
        modifier = Modifier
            .width(50.dp)
            .height(50.dp)
            .background(Color.Gray)
    ) { }
}

@Composable
fun ScrollRow(modifier: Modifier){
    LazyRow (
        modifier = Modifier.fillMaxWidth(),

        ) {
        item {
            repeat(10) {
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .background(Color.Red)
                ) {
                    Text(
                        modifier = Modifier,
                        text = "$it"
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
            }
        }
    }
}

@Composable
fun  ScrollColm(modifier: Modifier){
    LazyColumn(
        modifier = Modifier.fillMaxHeight()
    ) {
        item {
            repeat(10){
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .background(Color.Red)
                ) {
                    Text(
                        modifier = Modifier,
                        text = "$it"
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
            }
        }
    }
}

@Composable
fun ScrollMix(modifier: Modifier){
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth().height(100.dp)
            ) {
                item {
                    repeat(10){
                        Box(
                            modifier = Modifier
                                .width(50.dp)
                                .height(50.dp)
                                .background(Color.Red)
                        ) {
                            Text(
                                modifier = Modifier,
                                text = "$it"
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))

                    }
                }
            }
            repeat(times = 15){
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .background(Color.Blue)){
                    Text(
                        modifier = Modifier,
                        text = "$it"
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

    }
}