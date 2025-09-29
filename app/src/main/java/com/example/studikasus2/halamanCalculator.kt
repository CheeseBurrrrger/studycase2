package com.example.studikasus2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen() {
    var displayText by remember { mutableStateOf("0") }
    var operationText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(top = 16.dp),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF2D2D2D))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = operationText,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    textAlign = TextAlign.End,
                    color = Color(0xFFAAAAAA),
                    fontSize = 18.sp
                )
                Text(
                    text = displayText,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(2f),
                    textAlign = TextAlign.End,
                    color = Color.White,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "C",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Secondary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "±",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Secondary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "%",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Secondary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "÷",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Operator,
                    onClick = {  }
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "7",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "8",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "9",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "×",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Operator,
                    onClick = {  }
                )
            }

            // Row 3: 4, 5, 6, −
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "4",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = { }
                )
                CalculatorButton(
                    text = "5",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = { }
                )
                CalculatorButton(
                    text = "6",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {}
                )
                CalculatorButton(
                    text = "−",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Operator,
                    onClick = {}
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "1",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {  }
                )
                CalculatorButton(
                    text = "2",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {}
                )
                CalculatorButton(
                    text = "3",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {}
                )
                CalculatorButton(
                    text = "+",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Operator,
                    onClick = {}
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "0",
                    modifier = Modifier.weight(2f), // Takes 2 columns like in XML
                    buttonType = ButtonType.Primary,
                    onClick = {}
                )
                CalculatorButton(
                    text = ".",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Primary,
                    onClick = {}
                )
                CalculatorButton(
                    text = "=",
                    modifier = Modifier.weight(1f),
                    buttonType = ButtonType.Equals,
                    onClick = {}
                )
            }
        }
    }
}

enum class ButtonType {
    Primary,
    Secondary,
    Operator,
    Equals
}

@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    buttonType: ButtonType = ButtonType.Primary,
    onClick: () -> Unit
) {
    val backgroundColor = when (buttonType) {
        ButtonType.Primary -> Color(0xFF333333)
        ButtonType.Secondary -> Color(0xFFA6A6A6)
        ButtonType.Operator -> Color(0xFFFF9500)
        ButtonType.Equals -> Color(0xFFFF9500)
    }

    val textColor = when (buttonType) {
        ButtonType.Primary -> Color.White
        ButtonType.Secondary -> Color.Black
        ButtonType.Operator -> Color.White
        ButtonType.Equals -> Color.White
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxHeight()
            .aspectRatio(
                if (text == "0") 2f else 1f // Make 0 button wider
            ),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
@Preview
@Composable
fun CalculatorScreenPreview() {
    CalculatorScreen()
}