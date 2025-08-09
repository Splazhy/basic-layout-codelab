package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Call
import androidx.compose.material.icons.sharp.Email
import androidx.compose.material.icons.sharp.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                ComposeBusinessCardApp()
            }
        }
    }
}

@Composable
fun ComposeBusinessCardApp() {
    BusinessCard(
        painterResource(R.drawable.android_logo),
        "Teeratas Thiangtham",
        "Independent Game Developer",
        "+66 83 027 5641",
        "@kiwiteeratas",
        "teerataskiwi@gmail.com",
        Modifier.fillMaxSize()
    )
}

@Composable
fun BusinessCard(
    image: Painter,
    fullName: String,
    title: String,
    phoneNumber: String,
    handle: String,
    email: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = modifier.fillMaxSize().background(Color(0xffd2e8d5))
    ) {
        Column(
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.weight(1f)
        ) {
            Image(
                painter = image,
                contentDescription = null,
                modifier = Modifier.size(128.dp).background(Color(0xff073042))
            )
            Text(
                text = fullName,
                fontSize = 36.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xff006C39),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        Column(
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.weight(0.8f).padding(bottom = 72.dp)
        ) {
            Row {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Sharp.Call, contentDescription = null, tint = Color(0xff006C39))
                    Icon(Icons.Sharp.Share, contentDescription = null, tint = Color(0xff006C39))
                    Icon(Icons.Sharp.Email, contentDescription = null, tint = Color(0xff006C39))
                }
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(start =  16.dp)
                ) {
                    Text(phoneNumber)
                    Text(handle)
                    Text(email)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        ComposeBusinessCardApp()
    }
}