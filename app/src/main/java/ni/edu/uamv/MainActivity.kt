package ni.edu.uamv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ni.edu.uamv.ui.theme.DashboardScreen
import ni.edu.uamv.ui.theme.DStudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DStudioTheme {
                DashboardScreen()
            }
        }
    }
}