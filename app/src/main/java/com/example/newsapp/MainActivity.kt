package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                ListaNoticias()
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ListaNoticiasPreview() {
    NewsAppTheme {
        ListaNoticias()
    }
}

data class NewsItem(val title: String, val date: String, val imageUrl: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaNoticias() {
    val newsList = listOf(
        NewsItem("El presidente de EE.UU. no muestra signos de ...", "febrero 08 - 2024", "https://media.cnn.com/api/v1/images/stellar/prod/230428161428-donald-trump-new-hampshire-230427.jpg?c=16x9&q=h_720,w_1280,c_fill"),
        NewsItem("Bañarse en la piscina del desierto de Cleopatra", "febrero 10 - 2024", "https://tse4.mm.bing.net/th/id/OIP.8p_AFOyoGbzCFc6oqd7c6wHaF7?rs=1&pid=ImgDetMain&o=7&rm=3"),
        NewsItem("Gigantes tecnológicos que resaltan por ...", "febrero 12 - 2024", "https://assets.entrepreneur.com/content/3x2/2000/1691761141-artificial-intelligence-tools-0823-g1483224488copy.jpg"),
        NewsItem("El rover de Marte envía imagenes de ...", "febrero 15 - 2024", "https://www.semana.com/resizer/v2/APDNEGQMEVD4FCU535SSWIHHMI.jpg?auth=6c22370be04821f083c2babe788401244a882a1b3d60040a5c00f4f445770c3c&smart=true&quality=75&width=1280&height=720")
    )

    Scaffold(
        topBar = {
            Column(modifier = Modifier.padding(top = 48.dp, start = 16.dp, end = 16.dp)) {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Buscar") },
                    leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(50.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF5C6BC0),
                        unfocusedBorderColor = Color(0xFF5C6BC0)
                    )
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TabItem("Noticias", isSelected = true)
                    Spacer(modifier = Modifier.width(16.dp))
                    TabItem("Eventos", isEnabled = false)
                    Spacer(modifier = Modifier.width(16.dp))
                    TabItem("Clima", isEnabled = false)
                }
            }
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(span = { GridItemSpan(2) }) {
                Column {
                    Text(
                        "Ultimas noticias",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                    
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            TarjetaNoticiasDestacada(
                                title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
                                date = "febrero 08 - 2024",
                                color = Color(0xFF6356FF)
                            )
                        }
                        item {
                            TarjetaNoticiasDestacada(
                                title = "Bañarse en la piscina de C...",
                                date = "febrero 10 - 2024",
                                color = Color(0xFF6356FF)
                            )
                        }
                    }
                    
                    Text(
                        "Alrededor del mundo",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            }

            items(newsList) { news ->
                TarjetaNoticias(news = news)
            }
        }
    }
}

@Composable
fun TabItem(text: String, isSelected: Boolean = false, isEnabled: Boolean = true) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        val textColor = when {
            isSelected -> Color.Black
            !isEnabled -> Color.LightGray.copy(alpha = 0.6f)
            else -> Color.LightGray
        }
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(3.dp)
                    .background(Color(0xFF6356FF))
            )
        }
    }
}

@Composable
fun TarjetaNoticiasDestacada(title: String, date: String, color: Color) {
    Box(
        modifier = Modifier
            .width(220.dp)
            .height(180.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(color)
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight()) {
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 4
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = date,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TarjetaNoticias(news: NewsItem) {
    Box(
        modifier = Modifier
            .aspectRatio(0.8f)
            .clip(RoundedCornerShape(24.dp))
    ) {
        AsyncImage(
            model = news.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.48f)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(Color(0xFFD3D3D3))
                .padding(12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = news.title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 3,
                color = Color.Black
            )
        }
    }
}
