package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(nim: String, nama: String, email: String, alamat: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Detail Pendaftaran", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)

        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("NIM   : $nim", style = MaterialTheme.typography.bodyLarge)
                Text("Nama  : $nama", style = MaterialTheme.typography.bodyLarge)
                Text("Email : $email", style = MaterialTheme.typography.bodyLarge)
                Text("Alamat: $alamat", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
