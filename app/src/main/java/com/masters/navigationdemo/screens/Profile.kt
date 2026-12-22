package com.masters.navigationdemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.masters.navigationdemo.ui.theme.NavigationDemoTheme

@Composable
fun Profile(onClearBackStack: () -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Setup your profile",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onClearBackStack()
                }
            ) {
                Text("Go Home")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    NavigationDemoTheme {
        Profile(onClearBackStack = {})
    }
}