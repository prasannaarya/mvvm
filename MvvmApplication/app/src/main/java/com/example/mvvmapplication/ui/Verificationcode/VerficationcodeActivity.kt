package com.example.mvvmapplication.ui.Verificationcode

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvvmapplication.R
import dagger.hilt.android.AndroidEntryPoint

import kotlin.jvm.java
@AndroidEntryPoint
class VerficationcodeActivity : ComponentActivity() {
    private val viewModel: VerificationCodeViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val otp by viewModel.verificationCode
                .collectAsStateWithLifecycle()
            VerificationCodeScreen(
                otp=otp,
                onOtpChanged= {
                    viewModel.onVerificationCodeChange(it)
                },
                onVerifyClick={
                    viewModel.verifyCode()

                }
            )
        }
    }
}


@Composable
fun VerificationCodeScreen(
    otp: String,
    onOtpChanged: (String) -> Unit,
    onVerifyClick:()-> Unit
) {

    Column (modifier=Modifier.fillMaxSize().padding(20.dp)){

        Image(
            painter = painterResource(R.drawable.grouprunninglogo),
            contentDescription = "App Logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        BasicTextField(
            value = otp,
            onValueChange = {value->
                if (value.length<=6&&
                    value.all { it.isDigit() })
                {onOtpChanged(value)
            }},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            decorationBox = {


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            repeat(6) { index ->

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .border(
                            width = 1.dp,
                            color = Color.Gray,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = if (index < otp.length) {
                            otp[index].toString()
                        } else {
                            ""
                        },
                        fontSize = 20.sp
                    )
                }
            }
        }})
        Spacer(modifier= Modifier.padding(30.dp))
        Button(onClick = {onVerifyClick()},
            modifier = Modifier.fillMaxWidth()) {
            Text("verify")
        }
    }
}