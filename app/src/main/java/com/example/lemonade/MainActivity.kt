package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeScaffol()
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun LemonadeScaffol(){
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    Scaffold(modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF7E34D)
                ),
                title = {
                    Text(
                        "Lemonade",
                        fontWeight = FontWeight.Bold)
                }
            )
        }
    ) { innerPadding ->
        LemonadaApp(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun LemonadaApp(modifier: Modifier = Modifier) {
    var step by remember { mutableStateOf(1) }
    var exprimirCuenta by remember { mutableStateOf(0) }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when(step) {
            1 -> DiceWithButtonAndImage(
                image = painterResource(R.drawable.lemon_tree),
                contentDescription = "Tap the lemon tree to select a lemon",
                title = "Tap the lemon tree to select a lemon"
            ) {
                step = 2
                exprimirCuenta = (2..4).random()
            }
            2 -> DiceWithButtonAndImage(
                image = painterResource(R.drawable.lemon_squeeze),
                contentDescription = "Keep tapping the lemon to squeeze it",
                title = "Keep tapping the lemon to squeeze it"
            ) {
                exprimirCuenta--
                if(exprimirCuenta == 0){
                    step = 3
                }
            }
            3 -> DiceWithButtonAndImage(
                image = painterResource(R.drawable.lemon_drink),
                contentDescription = "Tap the lemonade to drink it",
                title = "Tap the lemonade to drink it"
            ) {
                step = 4
            }
            4 -> DiceWithButtonAndImage(
                image = painterResource(R.drawable.lemon_restart),
                contentDescription = "Tap the empty glass to start again",
                title = "Tap the empty glass to start again"
            ) {
                step = 1
            }
        }
    }
}

@Composable
fun DiceWithButtonAndImage(image : Painter,contentDescription : String?, title : String, onClick : ()-> Unit){
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 18.dp,
            alignment = Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC3ECD2)
            ),
            shape = RoundedCornerShape(20.dp)
        ){
            Image(
                contentDescription = contentDescription ,
                painter =image
            )
        }
        Spacer(
            modifier = Modifier.padding(16.dp)
        )
        Text(title)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LemonadeTheme {
        LemonadeScaffol()
    }
}