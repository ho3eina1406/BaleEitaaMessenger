package com.example.baleeitamessenger

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.AssistChip
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MessengerScreen { name, phone, message ->
                        val shareText = buildString {
                            if (name.isNotBlank()) append("برای: $name\n")
                            if (phone.isNotBlank()) append("شماره: $phone\n")
                            append("\n$message")
                        }
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        startActivity(Intent.createChooser(intent, "ارسال با بله یا ایتا"))
                    }
                }
            }
        }
    }
}

@Composable
private fun MessengerScreen(onShare: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var selectedApp by remember { mutableStateOf("بله") }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "مدیریت پیام‌های بله و ایتا",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Text(
            text = "مخاطب و متن را وارد کنید؛ سپس برنامه پیام‌رسان را از پنجره اشتراک‌گذاری اندروید انتخاب کنید.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("اطلاعات مخاطب", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = name, onValueChange = { name = it },
                    label = { Text("نام مخاطب") }, modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = phone, onValueChange = { phone = it },
                    label = { Text("شماره تلفن (اختیاری)") }, modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("انتخاب پیام‌رسان", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    AssistChip(onClick = { selectedApp = "بله" }, label = { Text(if (selectedApp == "بله") "✓ بله" else "بله") })
                    AssistChip(onClick = { selectedApp = "ایتا" }, label = { Text(if (selectedApp == "ایتا") "✓ ایتا" else "ایتا") })
                }
                Text("انتخاب فعلی: $selectedApp", style = MaterialTheme.typography.bodySmall)
            }
        }
        OutlinedTextField(
            value = message, onValueChange = { message = it },
            label = { Text("متن پیام") }, modifier = Modifier.fillMaxWidth(),
            minLines = 5
        )
        Button(
            onClick = { onShare(name.trim(), phone.trim(), message.trim()) },
            enabled = message.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ادامه و انتخاب برنامه برای ارسال")
        }
        Text(
            text = "نکته: این نسخه پیام را برای بازبینی در پنجره اشتراک‌گذاری آماده می‌کند. ارسال نهایی را خودتان داخل پیام‌رسان انجام می‌دهید.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center
        )
    }
}
