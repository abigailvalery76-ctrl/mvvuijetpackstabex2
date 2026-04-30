package com.abigail.feser.ui.theme.screens.lists

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abigail.feser.ui.theme.*

data class Match(
    val opponent: String,
    val date: String,
    val score: String,
    val venue: String,
    val isWin: Boolean? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomListScreen(navController: NavController) {
    val matches = listOf(
        Match("Real Madrid", "Jan 05, 2026", "2 - 1", "Old Trafford", true),
        Match("Bayern Munich", "Jan 12, 2026", "1 - 1", "Allianz Arena", null),
        Match("Manchester City", "Jan 20, 2026", "3 - 2", "Old Trafford", true),
        Match("Liverpool", "Feb 01, 2026", "2 - 0", "Anfield", true),
        Match("Arsenal", "Feb 15, 2026", "1 - 0", "Old Trafford", true),
        Match("Barcelona", "Feb 24, 2026", "2 - 2", "Camp Nou", null),
        Match("Chelsea", "Mar 05, 2026", "3 - 1", "Stamford Bridge", true),
        Match("Newcastle", "Mar 12, 2026", "4 - 0", "Old Trafford", true),
        Match("Tottenham", "Mar 20, 2026", "2 - 1", "Tottenham Stadium", true),
        Match("PSG", "Apr 02, 2026", "1 - 0", "Old Trafford", true)
    )

    val featuredMatches = listOf("Real Madrid", "Man City", "Liverpool", "Barcelona")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Match Fixtures 2026", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MufcRed,
                    titleContentColor = MufcWhite,
                    navigationIconContentColor = MufcWhite
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MufcBlack)
        ) {
            Text(
                text = "Featured Matches",
                color = MufcYellow,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            // LazyRow for swiping sideways
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(featuredMatches) { team ->
                    Card(
                        modifier = Modifier.size(width = 150.dp, height = 80.dp),
                        colors = CardDefaults.cardColors(containerColor = MufcYellow),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text(team, fontWeight = FontWeight.Bold, color = MufcBlack)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Recent Results",
                color = MufcWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            // LazyColumn for scrolling up and down
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(matches) { match ->
                    MatchItem(match)
                }
            }
        }
    }
}

@Composable
fun MatchItem(match: Match) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MufcWhite),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "vs ${match.opponent}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MufcBlack
                )
                Text(
                    text = match.venue,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Text(
                    text = match.date,
                    fontSize = 12.sp,
                    color = MufcRed,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = match.score,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    color = MufcBlack
                )
                val resultText = when (match.isWin) {
                    true -> "WIN"
                    false -> "LOSS"
                    null -> "DRAW"
                }
                val resultColor = when (match.isWin) {
                    true -> Color(0xFF4CAF50)
                    false -> MufcRed
                    null -> MufcYellow
                }
                Surface(
                    color = resultColor,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = resultText,
                        color = if (match.isWin == null) MufcBlack else MufcWhite,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun CustomListPreview() {
    CustomListScreen(rememberNavController())
}
