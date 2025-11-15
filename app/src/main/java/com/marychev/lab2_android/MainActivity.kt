package com.marychev.lab2_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.marychev.lab2_android.ui.theme.Lab2_AndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2_AndroidTheme {
                GreetingText(
                    message = "Royal Decree! \n" +
                            "Dear Nikita, \n" +
                            "His Majesty the King \n" +
                            "Invites you to a great feast! \n" +
                            "Come to the castle before sunset, \n" +
                            "otherwise, you risk losing your head! \n", from = "From King Arthur",
                    modifier = Modifier.padding(8.dp)
                )
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
            }
        }
    }

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Surface(color = Color.Yellow) {
//        Text(
//            text = "Hello, $name!",
//            modifier = modifier.padding(24.dp)
//        )
//    }
//}

    @Preview(showBackground = true)
//    showSystemUi = true,
//    name = "My Preview")

    @Composable
    fun RoyalInvitationPreview() {
        Lab2_AndroidTheme {
            GreetingText(
                message = "Royal Decree! \n" +
                        "Dear Nikita, \n" +
                        "His Majesty the King \n" +
                        "Invites you to a great feast! \n" +
                        "Come to the castle before sunset, \n" +
                        "otherwise, you risk losing your head! \n", from = "From King Arthur"
            )
//        Greeting("Nikita")
        }
    }

    @Composable
    fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = modifier
        ) {
            Text(
                text = message,
                fontSize = 20.sp,
                lineHeight = 40.sp,
                textAlign = TextAlign.Center
            )
            Text(
                text = from,
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(16.dp)
                    .align (alignment = Alignment.End)
            )
        }
    }
}
