package com.example.commerceapp.presentation.products

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ContextualFlowColumn
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.commerceapp.MainTab
import com.example.commerceapp.MainViewModel
import com.example.commerceapp.R
import com.example.commerceapp.domain.auth.LoginUiState
import com.example.commerceapp.domain.product.ProductViewModel
import com.example.commerceapp.domain.product.UiState
import com.example.commerceapp.ui.theme.CommerceAppTheme
import com.example.commerceapp.ui.theme.Primary
import com.example.commerceapp.ui.theme.PrimaryGray
import com.example.commerceapp.ui.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListProduct(
    viewModel: ProductViewModel = viewModel(),
    mainViewModel: MainViewModel = viewModel(),
    navController: NavController
) {
    LaunchedEffect(Unit) {
        viewModel.products()
    }
    val state by viewModel.state.collectAsState()
    val uiState by mainViewModel.uiState.collectAsState()
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val context = LocalContext.current
    val items = listOf(
        BottomNavItem("Status", R.drawable.ic_house, MainTab.HOME),
        BottomNavItem("Calls", R.drawable.ic_search, MainTab.SEARCH),
        BottomNavItem("Camera", R.drawable.ic_heart, MainTab.LIKED),
        BottomNavItem("Chats", R.drawable.ic_bag, MainTab.BAG),
        BottomNavItem("Settings", R.drawable.ic_person, MainTab.PROFILE)
    )
    val selectedTab = uiState.selectedTab

    CommerceAppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {

                    },
                    navigationIcon = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier
                                .clip(shape = CircleShape)
                                .padding(start = 20.dp)
                                .size(45.dp)){
                                Image(
                                    painter = painterResource(R.drawable.men_cat),
                                    contentDescription = "prof_image",
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Text(text = "John Smith",
                                fontSize = 20.sp,
                                modifier = Modifier.padding(start = 13.dp))
                        }
                    },
                    actions = {
                        Icon(
                            painter = painterResource(R.drawable.ic_search),
                            contentDescription = "search"
                        )
                    },
                )
            },
            bottomBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp, vertical = 16.dp)
                        .navigationBarsPadding(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items.forEachIndexed { index, item ->
                        val isSelected = item.tab == selectedTab
                        val iconColor = if (isSelected) Primary else PrimaryGray
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    mainViewModel.selectTab(item.tab)

                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = item.icon),
                                contentDescription = item.label,
                                modifier = Modifier.size(24.dp),
                                tint = iconColor
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            Box(
                Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                when (state) {
                    is UiState.Idle -> {
                        CircularProgressIndicator()
                    }
                    is UiState.Error -> {
                        Toast.makeText(
                            context,
                            (state as UiState.Error).message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    is UiState.Success -> {
                        LazyColumn {
                            item {
                                LazyRow {
                                    item {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier
                                                .padding(start = 20.dp)
                                                .clickable {
                                                    navController.navigate("men_cat")
                                                }) {
                                            Box(modifier = Modifier.clip(shape = CircleShape)){
                                                Image(
                                                    modifier = Modifier.size(62.dp),
                                                    painter = painterResource(R.drawable.men_cat),
                                                    contentDescription = "men_category",
                                                    contentScale = ContentScale.Crop
                                                )
                                            }
                                            Text(text = "Men",
                                                fontSize = 14.sp,
                                                modifier = Modifier.padding(top = 10.dp))
                                        }
                                    }
                                    item {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier.padding(start = 20.dp)
                                                .clickable {
                                                    navController.navigate("women_cat")
                                                }) {
                                            Box(modifier = Modifier.clip(shape = CircleShape)){
                                                Image(
                                                    modifier = Modifier.size(62.dp),
                                                    painter = painterResource(R.drawable.woman_cat),
                                                    contentDescription = "men_category",
                                                    contentScale = ContentScale.Crop
                                                )
                                            }
                                            Text(text = "Women",
                                                fontSize = 14.sp,
                                                modifier = Modifier.padding(top = 10.dp))
                                        }
                                    }
                                    item {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier.padding(start = 20.dp)
                                                .clickable {
                                                    navController.navigate("electronics")
                                                }) {
                                            Box(modifier = Modifier.clip(shape = CircleShape)){
                                                Image(
                                                    modifier = Modifier.size(62.dp),
                                                    painter = painterResource(R.drawable.electronics),
                                                    contentDescription = "men_category",
                                                    contentScale = ContentScale.Crop
                                                )
                                            }
                                            Text(text = "Electronics",
                                                fontSize = 14.sp,
                                                modifier = Modifier.padding(top = 10.dp))
                                        }
                                    }
                                    item {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier.padding(start = 20.dp)
                                                .clickable {
                                                    navController.navigate("jewelry")
                                                }) {
                                            Box(modifier = Modifier.clip(shape = CircleShape)){
                                                Image(
                                                    modifier = Modifier.size(62.dp),
                                                    painter = painterResource(R.drawable.jewelery),
                                                    contentDescription = "men_category",
                                                    contentScale = ContentScale.Crop
                                                )
                                            }
                                            Text(text = "Jewelery",
                                                fontSize = 14.sp,
                                                modifier = Modifier.padding(top = 10.dp))
                                        }
                                    }
                                }
                            }
                            item {
                                Spacer(Modifier.height(30.dp))
                                BannerSlider()
                            }
                            item {
                                Spacer(Modifier.height(30.dp))
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(text = "Trending Offers",
                                        fontSize = 20.sp,
                                        modifier = Modifier.padding(start = 20.dp,
                                            bottom = 18.dp))
                                    LazyRow {
                                        items(7){
                                            Column(
                                                modifier = Modifier
                                                    .padding(start = 20.dp)
                                                    .width(216.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                            ) {
                                                Card(modifier = Modifier
                                                    .clip(
                                                        RoundedCornerShape(10.dp)
                                                    )
                                                    .shadow(8.dp, RoundedCornerShape(10.dp)),
                                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                                    elevation = CardDefaults.cardElevation(defaultElevation = 18.dp)){
                                                    Column(horizontalAlignment = Alignment.CenterHorizontally,) {
                                                        Image(
                                                            painter = painterResource(R.drawable.trend_offer),
                                                            contentDescription = "trend"
                                                        )
                                                        Text(
                                                            text = "H&M",
                                                            modifier = Modifier.padding(top = 7.dp)
                                                        )
                                                        Text(
                                                            text = "Min 30% Off",
                                                            modifier = Modifier.padding(vertical = 7.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (state is UiState.Success) {
                                items((state as UiState.Success).products) { item ->
//                                Log.d("MyLog", "ListProduct: ${item.category}")
                                    ProductView(
                                        url = item.image,
                                        productName = item.title,
                                        price = item.price.toString()
                                    )
                                }
                            }
                        }
                    }

                    is UiState.Loading -> {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}
data class BottomNavItem(
    val label: String,
    val icon: Int,
    val tab: MainTab
)