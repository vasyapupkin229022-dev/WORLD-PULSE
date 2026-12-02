
package com.worldpulse.app

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val black = Color(0xFF050505)
            val white = Color(0xFFFFFFFF)
            val gray = Color(0xFF888888)

            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = black,
                    surface = Color(0xFF111111),
                    primary = white
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = black
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(22.dp)
                    ) {
                        Text(
                            "WORLD PULSE",
                            color = white,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "GLOBAL INFORMATION SYSTEM",
                            color = gray,
                            fontSize = 10.sp
                        )

                        Spacer(Modifier.height(35.dp))

                        Text(
                            "CURRENT TIME",
                            color = gray,
                            fontSize = 11.sp
                        )

                        Text(
                            SimpleDateFormat(
                                "HH:mm",
                                Locale.getDefault()
                            ).format(Date()),
                            color = white,
                            fontSize = 54.sp,
                            fontWeight = FontWeight.Light
                        )

                        Text(
                            SimpleDateFormat(
                                "EEEE, dd MMMM yyyy",
                                Locale.getDefault()
                            ).format(Date()),
                            color = gray,
                            fontSize = 13.sp
                        )

                        Spacer(Modifier.height(35.dp))

                        Text(
                            "WORLD OVERVIEW",
                            color = white,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {
                            InfoCard(
                                "SYSTEM",
                                "ONLINE",
                                Modifier.weight(1f)
                            )

                            InfoCard(
                                "DAY",
                                "IN PROGRESS",
                                Modifier.weight(1f)
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        InfoCard(
                            "WORLD PULSE",
                            "Your window to the world",
                            Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.weight(1f))

                        Text(
                            "WORLD PULSE  /  VERSION 1.0",
                            color = gray,
                            fontSize = 10.sp,
                            modifier = Modifier.align(
                                Alignment.CenterHorizontally
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                Color(0xFF151515),
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            title,
            color = Color(0xFF888888),
            fontSize = 10.sp
        )

        Spacer(Modifier.height(8.dp))

        Text(
            value,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
