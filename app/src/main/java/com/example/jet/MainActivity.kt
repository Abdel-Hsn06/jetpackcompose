package com.example.jet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jet.ui.theme.JETTheme
import com.example.jet.components.MyButton
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JETTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Greeting("zizo")
            Spacer(modifier = Modifier.height(20.dp))
            Nbrs()
            Spacer(modifier = Modifier.height(20.dp))
            lst()
            Spacer(modifier = Modifier.height(20.dp))
            MyCounter()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Bonjour $name!",
        modifier = modifier,
        fontSize = 24.sp
    )
}

@Composable
fun Nbrs() {
    Column {
        for (i in 1..100) {
            Text(
                text = "$i",
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun lst() {
    val list = arrayListOf("ahmed", "zizo", "sosso", "abdotiguer", "pedro")
    Column {
        for (i in list) {
            Text(
                text = i,
                fontSize = 20.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    JETTheme {
        MainScreen()
    }
}

@Composable
fun MyCounter() {
    var compteur by remember { mutableStateOf(0) }
    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = "compteur = $compteur",
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        MyButton(
            onClick = { compteur++ },
            text = "augmenter par 1"
        )
    }
}

