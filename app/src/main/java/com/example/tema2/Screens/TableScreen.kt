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
fun TableScreen(padding: PaddingValues, onButtonClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = "Table Layout",
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        val emptyCell = @Composable { Spacer(modifier = Modifier.weight(1f).padding(4.dp)) }
        val tableButton = @Composable { text: String ->
            Button(
                onClick = { onButtonClick(text) },
                modifier = Modifier.weight(1f).padding(4.dp),
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                )
            ) {
                Text(text)
            }
        }

        Column(modifier = Modifier.fillMaxWidth()) {

            Row(modifier = Modifier.fillMaxWidth()) {
                tableButton("1")
                tableButton("2")
                emptyCell()
                emptyCell()
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                emptyCell()
                tableButton("3")
                tableButton("4")
                emptyCell()
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                tableButton("5")
                emptyCell()
                emptyCell()
                tableButton("6")
            }
        }
    }
}
