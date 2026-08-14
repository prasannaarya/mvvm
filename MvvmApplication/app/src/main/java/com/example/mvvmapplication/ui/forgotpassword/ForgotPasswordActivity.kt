package com.example.mvvmapplication.ui.forgotpassword

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvvmapplication.R
import com.example.mvvmapplication.ui.Verificationcode.VerficationcodeActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ForgotPasswordActivity : ComponentActivity() {

    private val forgotPasswordViewModel: ForgotPasswordViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()


        setContent {

            ForgotPasswordScreen(forgotPasswordViewModel)
        }
    }
}


@Composable
fun ForgotPasswordScreen(
    viewModel: ForgotPasswordViewModel
) {

    val context = LocalContext.current

    val email =
        viewModel.email.collectAsStateWithLifecycle()

    val message=
        viewModel.message.collectAsStateWithLifecycle()

    val isSuccess =
        viewModel.isSuccess.collectAsStateWithLifecycle()


    LaunchedEffect(message.value) {

        if (message.value.isNotBlank()) {

            Toast.makeText(
                context,
                message.value,
                Toast.LENGTH_SHORT
            ).show()

            viewModel.clearMessage()
        }
    }
    LaunchedEffect(isSuccess.value) {
        if (isSuccess.value){ context.startActivity(
            Intent(context, VerficationcodeActivity::class.java)
        )
            viewModel.clearSucess()
    }}


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Image(
            painter = painterResource(
                R.drawable.grouprunninglogo
            ),
            contentDescription = "Running logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            OutlinedTextField(

                value = email.value,

                onValueChange = {
                    viewModel.onEmailChanged(it)
                },

                label = {
                    Text("Enter Your Email")
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )


            Spacer(
                modifier = Modifier.height(40.dp)
            )


            Button(

                onClick = {
                    viewModel.forgotPassword()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)

            ) {

                Text("Send Verification Code")
            }
        }
    }
}