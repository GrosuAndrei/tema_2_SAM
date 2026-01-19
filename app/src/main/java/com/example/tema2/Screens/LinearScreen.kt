package com.example.tema2.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LinearScreen(padding: PaddingValues, onButtonClick: (String) -> Unit) {
    val fixedWidth = 100.dp
    val fixedHeight = 55.dp

    val LinearButton = @Composable { text: String ->
        Button(
            onClick = { onButtonClick(text) },
            modifier = Modifier.width(fixedWidth).height(fixedHeight).padding(8.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            )
        ) {
            Text(text)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = "Linear Layout",
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row {
            LinearButton("1")
            LinearButton("2")
        }
        Row {
            LinearButton("3")
            LinearButton("4")
            LinearButton("5")
        }
    }
}