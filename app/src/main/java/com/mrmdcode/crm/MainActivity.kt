package com.mrmdcode.crm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mrmdcode.crm.ui.navigation.CrmNavGraph
import com.mrmdcode.crm.ui.theme.AndroidCrmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as CrmApplication
        setContent {
            AndroidCrmTheme {
                CrmNavGraph(application = app)
            }
        }
    }
}
