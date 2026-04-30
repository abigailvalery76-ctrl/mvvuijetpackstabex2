package com.abigail.feser.ui.theme.screens.store

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.abigail.feser.ui.theme.*

data class StoreItem(
    val name: String,
    val price: String,
    val category: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreScreen(navController: NavController) {
    val items = listOf(
        StoreItem("Home Jersey 25/26", "$85.00", "Kits", R.drawable.img_1),
        StoreItem("Away Jersey 25/26", "$85.00", "Kits", R.drawable.img_2),
        StoreItem("Third Jersey 25/26", "$85.00", "Kits", R.drawable.img_3),
        StoreItem("Custom Name Hoodie", "$75.00", "Apparel", R.drawable.img_4),
        StoreItem("MUFC Stanley Cup Red", "$45.00", "Drinkware", R.drawable.img_5),
        StoreItem("MUFC Stanley Cup Black", "$45.00", "Drinkware", R.drawable.img_7),
        StoreItem("Personalized Red Devil Mug", "$20.00", "Drinkware", R.drawable.img_8),
        StoreItem("Premium Wool Blanket", "$60.00", "Home", R.drawable.img_8),
        StoreItem("Winter Parka Jacket", "$130.00", "Apparel", R.drawable.img),
        StoreItem("Ceramic Club Cup", "$12.00", "Drinkware", R.drawable.img_1),
        StoreItem("Large Club Flag", "$30.00", "Accessories", R.drawable.img_2),
        StoreItem("Embroidered Scarf", "$25.00", "Accessories", R.drawable.img_3),
        StoreItem("Customized Phone Case", "$20.00", "Accessories", R.drawable.img_4),
        StoreItem("Official Match Ball", "$150.00", "Equipment", R.drawable.img_5)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MUFC CUSTOM STORE", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MufcRed,
                    titleContentColor = MufcWhite,
                    navigationIconContentColor = MufcWhite,
                    actionIconContentColor = MufcWhite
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
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(items) { item ->
                    ProductCard(item)
                }
            }
        }
    }
}

@Composable
fun ProductCard(item: StoreItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MufcYellow)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(MufcYellow.copy(alpha = 0.05f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = item.name,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1,
                color = MufcBlack
            )
            Text(
                text = item.category,
                fontSize = 12.sp,
                color = MufcRed
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.price,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                color = MufcBlack
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MufcBlack),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Add to Cart", fontSize = 12.sp, color = MufcWhite)
            }
        }
    }
}

@Preview
@Composable
fun StorePreview() {
    StoreScreen(rememberNavController())
}
