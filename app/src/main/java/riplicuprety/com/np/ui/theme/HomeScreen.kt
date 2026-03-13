package riplicuprety.com.np.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val todayWater = 1200
    val goalWater = 2500
    val progress = todayWater / goalWater.toFloat()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Drinkly Dashboard") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Hello, Riplic 👋",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard(title = "Today's Progress") {
                Text("$todayWater / $goalWater ml", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            DashboardCard(title = "Next Reminder") {
                Text("Next: 2:30 PM")
                Text("Message: Time to drink water 💧")
            }

            Spacer(modifier = Modifier.height(12.dp))

            DashboardCard(title = "Quick Add Water") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SmallWaterButton("250 ml")
                    SmallWaterButton("500 ml")
                    SmallWaterButton("Custom")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Features",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            FeatureCard("Water Count Clock", "Hourglass, streak, cup size")
            Spacer(modifier = Modifier.height(12.dp))
            FeatureCard("Personal Info", "Name, age, height, weight, goal")
            Spacer(modifier = Modifier.height(12.dp))
            FeatureCard("Goal Track", "Daily, weekly and monthly tracking")
        }
    }
}

@Composable
fun DashboardCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
fun FeatureCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(subtitle)
        }
    }
}

@Composable
fun SmallWaterButton(text: String) {
    Button(onClick = { }) {
        Text(text)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen()
    }
}