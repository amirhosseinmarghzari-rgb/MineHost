package com.minehost.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class ServerProfile(
    val name: String,
    val edition: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MineHostApp() }
    }
}

@Composable
fun MineHostApp() {
    var serverType by remember { mutableStateOf("Java") }
    var serverName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    val profiles = remember { mutableStateListOf<ServerProfile>() }

    val background = Color(0xFF101820)
    val card = Color(0xFF1D2A35)
    val green = Color(0xFF35C98A)

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = background) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Text(
                    text = "MineHost",
                    color = green,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Minecraft Server Manager",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = "Create a server profile",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = card),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("Server name", color = Color.White)
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = serverName,
                            onValueChange = {
                                serverName = it
                                message = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            label = { Text("Enter a name") }
                        )

                        Spacer(modifier = Modifier.height(18.dp))
                        Text("Minecraft edition", color = Color.White)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("Java", "Bedrock").forEach { edition ->
                                FilterChip(
                                    selected = serverType == edition,
                                    onClick = { serverType = edition },
                                    label = { Text(edition) }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = {
                                val cleanName = serverName.trim()
                                if (cleanName.isEmpty()) {
                                    message = "Enter a server name first."
                                } else if (profiles.any { it.name.equals(cleanName, true) }) {
                                    message = "A profile with this name already exists."
                                } else {
                                    profiles.add(ServerProfile(cleanName, serverType))
                                    serverName = ""
                                    message = "Profile added. Cloud deployment is not available yet."
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = green)
                        ) {
                            Text(
                                "Add server profile",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        message?.let {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(it, color = if (it.startsWith("Profile added")) green else Color(0xFFFFB4AB), fontSize = 13.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "My server profiles",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (profiles.isEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = card),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text("No profiles yet", color = Color.White, fontSize = 17.sp)
                            Text(
                                "Add a Java or Bedrock profile to see it here.",
                                color = Color.LightGray,
                                fontSize = 13.sp
                            )
                        }
                    }
                } else {
                    profiles.forEach { profile ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = card),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(profile.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                                    Text(profile.edition, color = green, fontSize = 13.sp)
                                }
                                Text("Not online", color = Color.LightGray, fontSize = 12.sp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Important: these are local profiles only. Real online Java and Bedrock hosting, cloud deployment, and account sync are not connected yet.",
                    color = Color(0xFFB7C4CC),
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "MineHost | Version 0.1.0",
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
