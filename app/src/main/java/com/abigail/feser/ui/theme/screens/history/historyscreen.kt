package com.abigail.feser.ui.theme.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(navController: NavController) {
    val trophies = listOf(
        "20 English League Titles",
        "13 FA Cups",
        "6 League Cups (Carabao Cup)",
        "3 UEFA Champions Leagues (1968, 1999, 2008)",
        "1 FIFA Club World Cup",
        "1 UEFA Europa League (2017)",
        "1 UEFA Cup Winners' Cup",
        "1 UEFA Super Cup",
        "1 Intercontinental Cup",
        "21 FA Community Shields"
    )

    val milestones = listOf(
        "1878: Founded as Newton Heath LYR Football Club.",
        "1902: Renamed to Manchester United.",
        "1945: Sir Matt Busby appointed manager, beginning the era of the 'Busby Babes'.",
        "1958: The Munich Air Disaster, a tragic moment that defined the club's resilience.",
        "1968: First English club to win the European Cup.",
        "1986: Sir Alex Ferguson takes charge, leading to 26 years of unprecedented success.",
        "1999: The Historic Treble - Premier League, FA Cup, and Champions League in one season.",
        "2008: Double winners, winning both the Premier League and Champions League.",
        "2013: Sir Alex Ferguson retires after winning his 13th Premier League title."
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MUFC HISTORY & TROPHIES", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MufcBlack,
                    titleContentColor = MufcWhite,
                    navigationIconContentColor = MufcWhite
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MufcWhite)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "The Red Devils Legacy",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MufcRed
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Manchester United is more than a football club; it is an institution built on the foundations of youth, courage, and success. From its humble beginnings in 1878 to becoming a global powerhouse, the club has survived tragedy and achieved glory at the highest levels of the game.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MufcBlack
                )
            }

            item {
                Text(
                    "Historical Milestones",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MufcRed
                )
            }

            items(milestones) { milestone ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MufcWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MufcBlack.copy(alpha = 0.1f)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        milestone,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MufcBlack
                    )
                }
            }

            item {
                Text(
                    "Trophy Cabinet",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MufcRed
                )
            }

            items(trophies) { trophy ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MufcYellow.copy(alpha = 0.1f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MufcYellow)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "🏆",
                            fontSize = 24.sp,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                        Text(
                            trophy,
                            fontWeight = FontWeight.Bold,
                            color = MufcBlack,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview
@Composable
fun HistoryPreview() {
    HistoryScreen(rememberNavController())
}
