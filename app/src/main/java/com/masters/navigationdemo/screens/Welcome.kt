package com.masters.navigationdemo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.masters.navigationdemo.ui.theme.NavigationDemoTheme
import com.masters.navigationdemo.ProfileScreen

@Composable
fun Welcome(
    onNavigation: (NavKey) -> Unit,
    name: String = ""
) {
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
                text = "Welcome $name",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onNavigation(ProfileScreen)
                }
            ) {
                Text("Set up your Profile")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomePreview() {
    NavigationDemoTheme {
        Welcome(
            onNavigation = {},
            name = "Anna"
        )
    }
}