
package com.vortex.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF09090B)
private val DarkCard = Color(0xFF18181B)
private val PhoenixRed = Color(0xFFDC2626)
private val White = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val colors = darkColorScheme(
                primary = PhoenixRed,
                background = Black,
                surface = DarkCard,
                onPrimary = White,
                onBackground = White,
                onSurface = White
            )

            MaterialTheme(colorScheme = colors) {
                VortexHome()
            }
        }
    }
}

@Composable
fun VortexHome() {
    var message by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf<Pair<String, Boolean>>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
            .padding(16.dp)
    ) {
        Text(
            text = "VORTEX AI",
            color = PhoenixRed,
            fontSize = 28.sp
        )

        Text(
            text = "YOUR PERSONAL AI ASSISTANT",
            color = Color.Gray,
            fontSize = 11.sp
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            color = PhoenixRed
        )

        if (messages.isEmpty()) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "V",
                    color = PhoenixRed,
                    fontSize = 72.sp
                )

                Text(
                    text = "WELCOME TO VORTEX",
                    color = White,
                    fontSize = 21.sp
                )

                Text(
                    text = "Your AI journey starts here.",
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { item ->
                    Surface(
                        color = if (item.second) PhoenixRed else DarkCard,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = item.first,
                            color = White,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                placeholder = { Text("Ask VORTEX AI...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PhoenixRed,
                    unfocusedBorderColor = Color.DarkGray,
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    cursorColor = PhoenixRed
                )
            )

            Button(
                onClick = {
                    if (message.isNotBlank()) {
                        messages.add(message to true)
                        messages.add(
                            "AI connection will be added in the next step."
                                    to false
                        )
                        message = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PhoenixRed
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Send")
            }
        }
    }
}
