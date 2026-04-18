package com.ferrinsa.fairpartner.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ferrinsa.fairpartner.mobile.ui.features.login.LoginScreen
import com.ferrinsa.fairpartner.mobile.ui.theme.FairPartnerTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FairPartnerTheme {


                LoginScreen()


            }
        }
    }
}