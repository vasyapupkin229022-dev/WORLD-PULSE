
package com.worldpulse.app

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.text.FontWeight
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar
import java.util.Locale

class PulseWidget : GlanceAppWidget() {

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        provideContent {
            val time = SimpleDateFormat(
                "HH:mm",
                Locale.getDefault()
            ).format(Date())

            val date = SimpleDateFormat(
                "dd MMM yyyy",
                Locale.getDefault()
            ).format(Date())

            val calendar = Calendar.getInstance()
            val minutes =
                calendar.get(Calendar.HOUR_OF_DAY) * 60 +
                calendar.get(Calendar.MINUTE)

            val progress = minutes * 100 / 1440

            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ColorProvider(Color(0xFF050505)))
                    .padding(14.dp)
            ) {
                Row {
                    Text(
                        "WORLD PULSE",
                        style = TextStyle(
                            color = ColorProvider(Color.White),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(GlanceModifier.width(8.dp))

                    Text(
                        "ONLINE",
                        style = TextStyle(
                            color = ColorProvider(Color(0xFF70D99A)),
                            fontSize = 10.sp
                        )
                    )
                }

                Spacer(GlanceModifier.height(8.dp))

                Row {
                    Column {
                        Text(
                            "LOCAL TIME",
                            style = TextStyle(
                                color = ColorProvider(Color.Gray),
                                fontSize = 10.sp
                            )
                        )

                        Text(
                            time,
                            style = TextStyle(
                                color = ColorProvider(Color.White),
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    Spacer(GlanceModifier.width(32.dp))

                    Column {
                        Text(
                            "DAY PROGRESS",
                            style = TextStyle(
                                color = ColorProvider(Color.Gray),
                                fontSize = 10.sp
                            )
                        )

                        Text(
                            "$progress%",
                            style = TextStyle(
                                color = ColorProvider(Color.White),
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Spacer(GlanceModifier.height(8.dp))

                Text(
                    date.uppercase(Locale.getDefault()),
                    style = TextStyle(
                        color = ColorProvider(Color.Gray),
                        fontSize = 10.sp
                    )
                )

                Spacer(GlanceModifier.height(5.dp))

                Text(
                    "GLOBAL / MARKET / SPACE / RADAR",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFBBBBBB)),
                        fontSize = 9.sp
                    )
                )
            }
        }
    }
}

class PulseWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = PulseWidget()
}
