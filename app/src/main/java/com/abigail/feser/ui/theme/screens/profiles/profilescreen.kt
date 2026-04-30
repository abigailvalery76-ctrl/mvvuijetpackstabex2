package com.abigail.feser.ui.theme.screens.profiles

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abigail.feser.R
import com.abigail.feser.navigation.ROUTE_CONTACT
import com.abigail.feser.ui.theme.*

data class UserProfile(
    val name: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSelectionScreen(navController: NavController) {
    val profiles = listOf(
        UserProfile("Abigail", R.drawable.img_1),
        UserProfile("Junior", R.drawable.img_2),
        UserProfile("Guest", R.drawable.img_3),
        UserProfile("Kids", R.drawable.img_4)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Image(
                        painter = painterResource(id = R.drawable.img),
                        contentDescription = "Logo",
                        modifier = Modifier.height(40.dp)
                    )
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = MufcWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MufcBlack,
                    titleContentColor = MufcWhite
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MufcBlack),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Who's Watching?",
                color = MufcWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(40.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(32.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(profiles) { profile ->
                    ProfileCard(profile) {
                        navController.navigate("$ROUTE_CONTACT/${profile.name}")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileCard(profile: UserProfile, onSelect: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onSelect() }
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MufcRed.copy(alpha = 0.2f))
        ) {
            Image(
                painter = painterResource(id = profile.imageRes),
                contentDescription = profile.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = profile.name,
            color = MufcWhite,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        )
    }
}

@Preview
@Composable
fun ProfilePreview() {
    ProfileSelectionScreen(rememberNavController())
}
