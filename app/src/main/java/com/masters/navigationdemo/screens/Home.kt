package com.masters.navigationdemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.masters.navigationdemo.WelcomeScreen

@Composable
fun Home(
    onNavigation: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    var userName by rememberSaveable {
        mutableStateOf("")
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CustomTextField(
                title = "Enter your name",
                textState = userName,
                onTextChange = {
                    userName = it
                }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onNavigation(
                        WelcomeScreen(userName.trim())
                    )
                },
                enabled = userName.isNotBlank()
            ) {
                Text("Register")
            }
        }
    }
}

@Composable
fun CustomTextField(
    title: String,
    textState: String,
    onTextChange: (String) -> Unit
) {
    OutlinedTextField(
        value = textState,
        onValueChange = onTextChange,
        singleLine = true,
        label = {
            Text(title)
        },
        modifier = Modifier.fillMaxWidth(),
        textStyle = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )
    )
}