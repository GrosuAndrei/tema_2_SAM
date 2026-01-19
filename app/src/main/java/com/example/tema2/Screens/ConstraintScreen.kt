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
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun ConstraintScreen(padding: PaddingValues, onButtonClick: (String) -> Unit) {
    val fixedWidth = 100.dp
    val fixedHeight = 55.dp
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = "Constraint Layout",
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
            val (btn1, btn2, btn3) = createRefs()

            Button(
                onClick = {onButtonClick("1") },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                ),
                modifier = Modifier.constrainAs(btn1) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }.width(fixedWidth).height(fixedHeight).padding(8.dp)
            ) { Text("1") }

            Button(
                onClick = {onButtonClick("2") },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                ),
                modifier = Modifier.constrainAs(btn2) {
                    start.linkTo(btn1.end)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                }.width(fixedWidth).height(fixedHeight).padding(8.dp)
            ) { Text("2") }

            Button(
                onClick = {onButtonClick("3") },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                ),
                modifier = Modifier.constrainAs(btn3) {
                    top.linkTo(btn2.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }.width(fixedWidth).height(fixedHeight).padding(8.dp)
            ) { Text("3") }
        }
    }
}