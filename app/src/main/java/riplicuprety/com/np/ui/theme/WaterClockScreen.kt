package riplicuprety.com.np.ui.theme


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaterClockScreen() {
    var selectedCup by remember { mutableStateOf("250 ml") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Water Count Clock") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Hourglass Water Counter",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFD6EEFF)),
                contentAlignment = Alignment.Center
            ) {
                Text("⏳", fontSize = 70.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("When water is added, the hourglass flips.")
            Text("Nice! Keep going 💧")

            Spacer(modifier = Modifier.height(20.dp))

            InfoCard("Current Water Count", "1500 ml")
            Spacer(modifier = Modifier.height(12.dp))
            InfoCard("Current Streak", "3 days in a row")
            Spacer(modifier = Modifier.height(12.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Default Cup Size",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        CupOption("250 ml", selectedCup) { selectedCup = it }
                        CupOption("300 ml", selectedCup) { selectedCup = it }
                        CupOption("500 ml", selectedCup) { selectedCup = it }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title)
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}

@Composable
fun CupOption(text: String, selectedCup: String, onSelect: (String) -> Unit) {
    val isSelected = text == selectedCup

    Card(
        modifier = Modifier.clickable { onSelect(text) },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFBBDEFB) else Color.White
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterClockScreenPreview() {
    MaterialTheme {
        WaterClockScreen()
    }
}