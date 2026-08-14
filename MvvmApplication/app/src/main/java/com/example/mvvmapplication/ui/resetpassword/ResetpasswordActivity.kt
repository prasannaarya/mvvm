package com.example.mvvmapplication.ui.resetpassword

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class ResetpasswordActivity : ComponentActivity() {
    private val CreatenewpasswordViewModel: ResetpasswordViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Resetscreen(CreatenewpasswordViewModel)
        }
    }
}
@Composable
fun Resetscreen(){
    var newpassword = ResetpasswordViewModel.
    var confirmpassword
}