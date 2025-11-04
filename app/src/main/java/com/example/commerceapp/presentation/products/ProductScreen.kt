package com.example.commerceapp.presentation.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.commerceapp.R
import com.example.commerceapp.domain.product.ProductViewModel
import com.example.commerceapp.domain.product.UiState
import com.example.commerceapp.ui.theme.CommerceAppTheme
import com.example.commerceapp.ui.theme.Primary
import com.example.commerceapp.ui.theme.PrimaryGray
import com.example.commerceapp.ui.theme.White
import retrofit2.http.Url

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(
    categoryName: String,
    productViewModel: ProductViewModel = viewModel(),
    navController: NavController
){
    LaunchedEffect(Unit) {
        productViewModel.products()
    }
    val state by productViewModel.state.collectAsState()
    CommerceAppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {},
                    navigationIcon = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    navController.popBackStack()
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_arrow_back),
                                    contentDescription = "back"
                                )
                            }

                            Text(text = categoryName,
                                fontSize = 20.sp,
                                modifier = Modifier.padding(start = 13.dp))
                        }
                    },
                    actions = {
                        Row {
                            Icon(
                                painter = painterResource(R.drawable.ic_search),
                                contentDescription = "back"
                            )
                            Icon(
                                modifier = Modifier.padding(start = 20.dp),
                                painter = painterResource(R.drawable.ic_heart),
                                contentDescription = "back"
                            )
                            Icon(
                                modifier = Modifier.padding(start = 20.dp),
                                painter = painterResource(R.drawable.ic_bag),
                                contentDescription = "back"
                            )
                        }
                    }
                )
            }
        ) {paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)
                .fillMaxSize()){
                when (val uiState = state) {
                    is UiState.Success -> {
                        LazyColumn {
                            items(uiState.products.filter { it.category == categoryName }) { item ->
                                ProductView(
                                    url = item.image,
                                    productName = item.title,
                                    price = item.price.toString()
                                )
                            }
                        }
                    }

                    is UiState.Loading -> {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }

                    is UiState.Error -> {
                        Text(
                            text = "Ошибка: ${uiState.message}",
                            color = Color.Red,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    UiState.Idle -> {
                        // можно показать заглушку или ничего
                    }
                }
//                LazyColumn {
//                    items((state as UiState.Success).products.filter { it.category == categoryName }){item ->
//                        ProductView(
//                            url = item.image,
//                            productName = item.title,
//                            price = item.price.toString()
//                        )
//                    }
//                }
            }
        }
    }


}


@Composable
fun ProductView(
    url: String,
    productName: String,
    brandName: String = "Brand Name",
    price: String
){
    Box(modifier = Modifier.padding(horizontal = 20.dp)
        .fillMaxWidth()){
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth()) {
                Box(modifier = Modifier
                    .width(119.dp)
                    .height(223.dp)
                    .clip(
                    RoundedCornerShape(10.dp)
                )){
                    AsyncImage(
                        modifier = Modifier.fillMaxSize(),
                        model = url,
                        contentDescription = ""
                    )
                }
                Column(
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    Box(modifier = Modifier
                        .width(30.dp)
                        .height(110.dp)
                        .clip(
                        RoundedCornerShape(10.dp)
                    )){
                        AsyncImage(
                            modifier = Modifier.fillMaxSize(),
                            model = url,
                            contentDescription = ""
                        )
                    }
                    Box(modifier = Modifier
                        .padding(top = 10.dp)
                        .width(30.dp)
                        .height(110.dp)
                        .clip(
                        RoundedCornerShape(10.dp)
                    )){
                        AsyncImage(
                            modifier = Modifier.fillMaxSize(),
                            model = url,
                            contentDescription = ""
                        )
                    }
                }
            }
            Text(text = productName,
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 16.dp))
            Text(text = brandName,
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 5.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 7.dp)
            ) {
                Text(text = price,
                    color = PrimaryGray,
                    style = TextStyle(
                        textDecoration = TextDecoration.LineThrough,
                        fontSize = 14.sp,
                        color = PrimaryGray
                    )
                )
                Text(text = price,
                    modifier = Modifier.padding(start = 17.dp),
                    fontSize = 20.sp
                )
                Text(text = "(20% Off)",
                    modifier = Modifier.padding(start = 10.dp),
                    fontSize = 14.sp,
                    color = Color.Green
                )
            }
            Spacer(Modifier.height(15.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.border(
                        width = 2.dp,
                        color = Primary,
                        shape = RoundedCornerShape(10.dp)
                    )
                ){
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 38.dp)) {
                        Text(text = "WishList",
                            fontSize = 14.sp)
                        Icon(painter = painterResource(R.drawable.ic_heart),
                            contentDescription = "",
                            modifier = Modifier.padding(start = 22.dp)
                                .size(18.dp))
                    }
                }
                Spacer(Modifier.width(13.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.background(
                        color = Primary,
                        shape = RoundedCornerShape(10.dp)
                    )
                ){
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 33.dp, vertical = 10.dp)) {
                        Text(text = "Add to Bag",
                            color = White,
                            fontSize = 14.sp
                        )
                        Icon(painter = painterResource(R.drawable.ic_bag),
                            contentDescription = "",
                            tint = White,
                            modifier = Modifier.padding(start = 22.dp)
                                .size(18.dp))
                    }
                }

            }
        }
    }
}