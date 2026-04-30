package com.abigail.feser.ui.theme.screens.coaches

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

data class Coach(
    val name: String,
    val period: String,
    val notable: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoachScreen(navController: NavController) {
    val coaches = listOf(
        Coach("Ruben Amorim", "2024 - Present", "Current Manager"),
        Coach("Erik ten Hag", "2022 - 2024", "Won FA Cup & Carabao Cup"),
        Coach("Ole Gunnar Solskjaer", "2018 - 2021", "Club Legend as Player"),
        Coach("Jose Mourinho", "2016 - 2018", "Won Europa League & League Cup"),
        Coach("Louis van Gaal", "2014 - 2016", "Won FA Cup"),
        Coach("David Moyes", "2013 - 2014", "Chosen One"),
        Coach("Sir Alex Ferguson", "1986 - 2013", "Most Successful Manager (38 Trophies)"),
        Coach("Ron Atkinson", "1981 - 1986", "Won 2 FA Cups"),
        Coach("Dave Sexton", "1977 - 1981", ""),
        Coach("Tommy Docherty", "1972 - 1977", "Won FA Cup"),
        Coach("Sir Matt Busby", "1945 - 1969", "Won first European Cup (1968)"),
        Coach("Ernest Mangnall", "1903 - 1912", "First Manager to win League Title")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MUFC MANAGERS HISTORY", fontWeight = FontWeight.Bold) },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Legacy Leaders",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MufcRed
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(coaches) { coach ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MufcWhite),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MufcYellow),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = coach.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MufcBlack
                            )
                            Surface(
                                color = MufcRed,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = coach.period,
                                    color = MufcWhite,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (coach.notable.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = coach.notable,
                                style = MaterialTheme.typography.bodySmall,
                                color = MufcRed,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun CoachPreview() {
    CoachScreen(rememberNavController())
}
