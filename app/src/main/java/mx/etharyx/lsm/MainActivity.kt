package mx.etharyx.lsm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import mx.etharyx.lsm.ui.EtharyxApp
import mx.etharyx.lsm.ui.theme.EtharyxLsmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EtharyxLsmTheme {
                EtharyxApp()
            }
        }
    }
}
