package com.abigail.feser.ui.theme.screens.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abigail.feser.R
import com.abigail.feser.navigation.*
import com.abigail.feser.ui.theme.MufcBlack
import com.abigail.feser.ui.theme.MufcRed
import com.abigail.feser.ui.theme.MufcWhite
import com.abigail.feser.ui.theme.MufcYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController, firstName: String = "Abigail") {
    var showCalendar by remember { mutableStateOf(false) }

    if (showCalendar) {
        AlertDialog(
            onDismissRequest = { showCalendar = false },
            confirmButton = {
                TextButton(onClick = { showCalendar = false }) { Text("Close", color = MufcRed) }
            },
            title = { Text("Fixtures 2026", fontWeight = FontWeight.Bold, color = MufcRed) },
            text = {
                Column {
                    Text("• vs Real Madrid (Jan 05, 2026)", fontWeight = FontWeight.SemiBold)
                    Text("• vs Bayern Munich (Jan 12, 2026)")
                    Text("• vs Man City (Jan 20, 2026)", color = MufcRed, fontWeight = FontWeight.Bold)
                    Text("• vs Liverpool (Feb 01, 2026)")
                    Text("• vs Arsenal (Feb 15, 2026)")
                }
            },
            containerColor = MufcWhite,
            titleContentColor = MufcBlack
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "DASHBOARD",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Hello, $firstName!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MufcRed,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                },
                navigationIcon = {
                    Box {
                        var expanded by remember { mutableStateOf(false) }
                        IconButton(onClick = { expanded = true }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Squad List") },
                                onClick = {
                                    expanded = false
                                    navController.navigate(ROUTE_SQUAD)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Match Fixtures") },
                                onClick = {
                                    expanded = false
                                    navController.navigate(ROUTE_MATCHES)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Coaches History") },
                                onClick = {
                                    expanded = false
                                    navController.navigate(ROUTE_COACHES)
                                }
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { showCalendar = true }) {
                        Icon(Icons.Default.CalendarMonth, contentDescription = "Calendar", tint = MufcRed)
                    }
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MufcWhite,
                    titleContentColor = MufcBlack,
                    navigationIconContentColor = MufcBlack,
                    actionIconContentColor = MufcBlack
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MufcWhite)
                .verticalScroll(rememberScrollState())
        ) {
            // Hero Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                border = BorderStroke(2.dp, MufcYellow)
            ) {
                Box(modifier = Modifier.height(220.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_6),
                        contentDescription = "Header Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, MufcBlack.copy(alpha = 0.9f))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "Manchester United",
                            color = MufcWhite,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Building and making legends. The Theater of Dreams.",
                            color = MufcYellow,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Text(
                text = "Explore Features",
                modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 16.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MufcBlack
            )

            // Grid Layout for Dashboard Items
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    DashboardItem(
                        title = "Home",
                        icon = Icons.Default.Home,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_HOME) }
                    )
                    DashboardItem(
                        title = "About Us",
                        icon = Icons.Default.Info,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_HISTORY) }
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    DashboardItem(
                        title = "Contact",
                        icon = Icons.Default.Call,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_CONTACT) }
                    )
                    DashboardItem(
                        title = "Store",
                        icon = Icons.Default.ShoppingCart,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_STORE) }
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    DashboardItem(
                        title = "Fixtures",
                        icon = Icons.Default.SportsSoccer,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_MATCHES) }
                    )
                    DashboardItem(
                        title = "Squad",
                        icon = Icons.Default.Group,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_SQUAD) }
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    DashboardItem(
                        title = "Coaches",
                        icon = Icons.Default.Person,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(ROUTE_COACHES) }
                    )
                    // Placeholder or spacer if needed
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun DashboardItem(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = modifier.height(130.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MufcWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier.size(60.dp),
                shape = CircleShape,
                color = MufcRed
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    modifier = Modifier.padding(16.dp),
                    tint = MufcYellow
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MufcBlack
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(rememberNavController(), "Abigail")
}
