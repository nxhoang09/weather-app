package com.example.weatherapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.weatherapp.BuildConfig

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = hiltViewModel()
) {
    val weather by viewModel.weatherData.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    var cityInput by remember { mutableStateOf("") }

    val backgroundColor = Color(0xFF67A3F6)
    val textColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {

            OutlinedTextField(
                value = cityInput,
                onValueChange = { cityInput = it },
                placeholder = { Text("Nhập tên thành phố...", color = textColor.copy(alpha = 0.7f)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor,
                    focusedBorderColor = textColor,
                    unfocusedBorderColor = textColor.copy(alpha = 0.5f),
                    cursorColor = textColor
                ),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (cityInput.isNotBlank()) {
                                viewModel.fetchWeather(cityInput, BuildConfig.API_KEY)
                            }
                        }
                    ) {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = textColor)
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (isLoading) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = textColor)
            }
        } else if (error != null) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(text = error!!, color = Color(0xFFFFCDD2), fontSize = 18.sp)
            }
        } else if (weather != null) {
            val w = weather!!

            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${w.main.temp.toInt()}°",
                            color = textColor,
                            fontSize = 110.sp,
                            fontWeight = FontWeight.Thin
                        )
                        val iconCode = w.weather.firstOrNull()?.icon
                        if (iconCode != null) {
                            AsyncImage(
                                model = "https://openweathermap.org/img/wn/$iconCode@4x.png",
                                contentDescription = "Weather Icon",
                                modifier = Modifier.size(130.dp).offset(y = (-10).dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = w.name,
                            color = textColor,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Normal
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = textColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Column(modifier = Modifier.align(Alignment.BottomStart)) {
                    Text(
                        text = "Độ ẩm: ${w.main.humidity}%",
                        color = textColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                    val sdf = remember { SimpleDateFormat("E, hh:mm a", Locale("vi", "VN")) }
                    val currentTime = remember { sdf.format(Date()) }

                    Text(
                        text = currentTime,
                        color = textColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        } else {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Nhập tên thành phố để xem thời tiết", color = textColor.copy(alpha = 0.8f), fontSize = 16.sp)
            }
        }
    }
}