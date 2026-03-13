package riplicuprety.com.np.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalTrackScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Goal Track") })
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
                text = "Track Your Progress",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            GoalInfoCard("Water Count", "2100 ml")
            Spacer(modifier = Modifier.height(12.dp))
            GoalInfoCard("Goal Met", "Yes ✅")
            Spacer(modifier = Modifier.height(12.dp))
            GoalInfoCard("Weekly Track", "5 / 7 days completed")
            Spacer(modifier = Modifier.height(12.dp))
            GoalInfoCard("Monthly Track", "22 / 30 days completed")

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Weekly Progress",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DayCircle("M", true)
                DayCircle("T", true)
                DayCircle("W", false)
                DayCircle("T", true)
                DayCircle("F", true)
                DayCircle("S", false)
                DayCircle("S", true)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Monthly Summary",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "You reached your hydration goal on 22 days this month.",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun GoalInfoCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title)
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}

@Composable
fun DayCircle(day: String, completed: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(if (completed) Color(0xFF64B5F6) else Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text(day, color = Color.White)
        }

        Spacer(modifier = Modifier.height(4.dp))
        Text(if (completed) "✓" else "✗")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GoalTrackScreenPreview() {
    MaterialTheme {
        GoalTrackScreen()
    }
}