package com.example.mgpa1.ui.pages

import android.R
import android.icu.text.CaseMap
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// This file is mainly a reference file to refer back to as we create our own pages
@Composable
fun MockScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(48.dp).clip(CircleShape).background(Color.Red))                     // ← the avatar
            Spacer(Modifier.width(12.dp))
            Column {
                Text("This is a title!", style = MaterialTheme.typography.titleMedium)
                Text("This is a subtitle!", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.weight(1f))
            Text("♡", Modifier.clickable { /* TODO 6b */ })
        }

        Spacer(Modifier.height(24.dp))

        Row(Modifier.fillMaxWidth()) {
            Stat(value = "8", label = "done", Modifier.weight(1f))
            Stat(value = "4", label = "active", Modifier.weight(1f))
            Stat(value = "2", label = "overdue", Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        Text("This is a header!")
        HorizontalDivider()

        Column {
            TaskRow(
                title = "Submit A1 Draft",
                date = "4 Dec",
                modifier = Modifier.background(Color.Red)
            )
            TaskRow(
                title = "Read The Rubric",
                date = "2 Dec",
                modifier = Modifier.background(Color.Green)
            )
            TaskRow(
                title = "Set up the emulator",
                date = "1 Dec",
                modifier = Modifier.background(Color.Gray)
            )
        }

        Spacer(Modifier.weight(1f))     // pushes the buttons to the bottom

        Row {
            Button(onClick = {}, modifier = Modifier.weight(1f)) {
                Text("Add task")
            }
            Spacer(Modifier.weight(0.1f))
            Button(onClick = {}, modifier = Modifier.weight(1f)) {
                Text("View all")
            }
        }
    }
}

/** One statistic: a big number over a small label. */
@Composable
private fun Stat(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineSmall)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

/** One row in the list: a dot, a title that flexes, and a date. */
@Composable
private fun TaskRow(title: String, date: String, modifier: Modifier = Modifier) {
    Row (verticalAlignment = Alignment.CenterVertically){
        Box(Modifier.size(10.dp).background(Color.Black, CircleShape))
        Spacer(Modifier.weight(0.01f))
        Text(title, modifier.weight(1f))
        Text(date, modifier.weight(0.3f))
    }
}

@Preview(showBackground = true)
@Composable
private fun MockScreenPreview() {
    MaterialTheme { MockScreen() }
}
