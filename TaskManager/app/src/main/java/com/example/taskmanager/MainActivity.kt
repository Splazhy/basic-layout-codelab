package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                ComposeTaskManagerApp()
            }
        }
    }
}

@Composable
fun ComposeTaskManagerApp() {
    TasksCompleted(image = painterResource(R.drawable.ic_task_completed))
}

@Composable
fun TasksCompleted(image: Painter, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painter = image, contentDescription = null)
        Text(text = "All tasks completed", fontWeight = FontWeight.Bold, modifier = modifier.padding(top = 24.dp, bottom = 8.dp))
        Text(text = "Nice work!", modifier = modifier)
    }
}

@Preview(showBackground = true)
@Composable
fun TasksCompletedPreview() {
    TaskManagerTheme {
        ComposeTaskManagerApp()
    }
}