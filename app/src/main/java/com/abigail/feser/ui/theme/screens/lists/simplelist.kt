package com.abigail.feser.ui.theme.screens.lists

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abigail.feser.ui.theme.*

data class Player(
    val name: String,
    val position: String,
    val number: String,
    val category: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleListScreen(navController: NavController) {
    // Manchester United Squad for 2025/26 Season
    val players = listOf(
        Player("Diogo Costa", "Goalkeeper", "99", "Goalkeepers"),
        Player("Lisandro Martinez", "Center Back", "6", "Defenders"),
        Player("Matthijs de Ligt", "Center Back", "4", "Defenders"),
        Player("Leny Yoro", "Center Back", "15", "Defenders"),
        Player("Goncalo Inacio", "Center Back", "25", "Defenders"),
        Player("Diogo Dalot", "Full Back", "20", "Defenders"),
        Player("Noussair Mazraoui", "Full Back", "3", "Defenders"),
        Player("Kobbie Mainoo", "Midfielder", "37", "Midfielders"),
        Player("Bruno Fernandes", "Attacking Midfielder", "8", "Midfielders"),
        Player("Joao Neves", "Midfielder", "88", "Midfielders"),
        Player("Manuel Ugarte", "Defensive Midfielder", "25", "Midfielders"),
        Player("Mason Mount", "Midfielder", "7", "Midfielders"),
        Player("Rafael Leao", "Winger", "10", "Forwards"),
        Player("Bryan Mbeumo", "Winger/Forward", "19", "Forwards"),
        Player("Matheus Cunha", "Forward/Striker", "12", "Forwards"),
        Player("Marcus Rashford", "Forward", "10", "Forwards"),
        Player("Rasmus Hojlund", "Striker", "9", "Forwards"),
        Player("Joshua Zirkzee", "Forward", "11", "Forwards"),
        Player("Amad Diallo", "Winger", "16", "Forwards")
    )

    val categories = listOf("All", "Goalkeepers", "Defenders", "Midfielders", "Forwards")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MUFC SQUAD 2025/26", fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MufcWhite)
        ) {
            Text(
                text = "Squad Categories",
                color = MufcRed,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = category == "All",
                        onClick = { },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MufcRed,
                            selectedLabelColor = MufcWhite,
                            containerColor = MufcYellow.copy(alpha = 0.2f),
                            labelColor = MufcBlack
                        )
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(top = 16.dp), color = MufcYellow, thickness = 2.dp)

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(players) { player ->
                    PlayerCard(player)
                }
            }
        }
    }
}

@Composable
fun PlayerCard(player: Player) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MufcWhite),
        elevation = CardDefaults.cardElevation(6.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MufcYellow),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(54.dp),
                shape = CircleShape,
                color = MufcRed
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = player.number,
                        color = MufcYellow,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = player.name.uppercase(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = MufcBlack
                )
                Text(
                    text = player.position,
                    fontSize = 14.sp,
                    color = MufcRed,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview
@Composable
fun SimpleListPreview() {
    SimpleListScreen(rememberNavController())
}
