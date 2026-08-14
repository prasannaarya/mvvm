package com.example.mvvmapplication.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mvvmapplication.R
import com.example.mvvmapplication.ui.welcomescreen.WelcomeActivity
import kotlinx.coroutines.delay
import kotlin.jvm.java

class  SplashActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SplashScreen(){
                startActivity(Intent(this, WelcomeActivity::class.java))
                finish()
            }
        }
    }
}


@Composable
fun SplashScreen(onTimeout:()-> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }
    Image(painter = painterResource(R.drawable.grouprunninglogo)
    , contentDescription = "Splash Screen",
        contentScale = ContentScale.Fit,
        modifier = Modifier.height(320.dp))
}