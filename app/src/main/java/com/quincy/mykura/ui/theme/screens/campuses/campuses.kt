package com.quincy.mykura.ui.theme.screens.campuses

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.quincy.mykura.R
import com.quincy.mykura.navigation.ROUTE_CANDIDATES
import com.quincy.mykura.navigation.ROUTE_SIGNUP

@Composable
fun CampusesScreen(navController: NavHostController) {
    // List of organizations/campuses
    val campuses = listOf(
        Campus("University of Nairobi", R.drawable.uon),
        Campus("Westlands", R.drawable.img),
        Campus("Town Campus", R.drawable.img),
        Campus("Mombasa", R.drawable.img),
        Campus("Kisumu", R.drawable.img),
        Campus("Nakuru", R.drawable.img)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Image (img.png)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img),
                contentDescription = "Header Image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            
            // Professional overlay for text readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )
            
            Text(
                text = "Our Campuses",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Professional UI: LazyVerticalGrid to create two columns of cards
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(campuses) { campus ->
                CampusItemCard(campus = campus) {
                    // Linked to Candidates screen
                    navController.navigate(ROUTE_SIGNUP)
                }
            }
        }
    }
}

@Composable
fun CampusItemCard(campus: Campus, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(8.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Organization/Campus Logo
            Image(
                painter = painterResource(id = campus.logo),
                contentDescription = campus.name,
                modifier = Modifier
                    .size(120.dp)
                    .padding(2.dp),
                contentScale = ContentScale.Fit
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Organization/Campus Name
            Text(
                text = campus.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

data class Campus(val name: String, val logo: Int)

@Preview(showBackground = true)
@Composable
fun CampusesScreenPreview() {
    CampusesScreen(rememberNavController())
}
