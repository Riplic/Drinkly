package riplicuprety.com.np

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import riplicuprety.com.np.ui.theme.GoalTrackScreen
import riplicuprety.com.np.ui.theme.HomeScreen
import riplicuprety.com.np.ui.theme.LoginScreen
import riplicuprety.com.np.ui.theme.PersonalInfoScreen
import riplicuprety.com.np.ui.theme.WaterClockScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*
        setContent {
            MaterialTheme {
                HomeScreen()
            }
        }

         */


        /*
        w
            }

         */


        setContent {
            MaterialTheme {
                GoalTrackScreen()
            }



        /*
        setContent {
            MaterialTheme {
                PersonalInfoScreen()
            }

         */



        /*
        setContent {
            MaterialTheme {
                WaterClockScreen()
            }

         */


        }
    }
}