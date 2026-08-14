package com.example.mvvmapplication.ui.welcomescreen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mvvmapplication.R
import com.example.mvvmapplication.ui.login.LoginActivity
import com.example.mvvmapplication.ui.registerscreen.RegisterAvtivity

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            welcome()
        }
    }}
@Composable
fun welcome(){
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) { Image(painter= painterResource(R.drawable.grouprunninglogo),
        contentDescription = "logo"
        , modifier = Modifier.weight(1f),
        contentScale = ContentScale.Fit)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Run Together. Grow Together.\n\nJoin thousands of runners, complete exciting challenges, track every step, and achieve your fitness goals together."
        )

        Spacer(modifier = Modifier.weight(0.5f))

        Button(
            onClick = {
                context.startActivity(Intent(context, RegisterAvtivity::class.java))
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                context.startActivity(Intent(context, LoginActivity::class.java))
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Login")
        }
    }}