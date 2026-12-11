package com.example.schedulewidget

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.*
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class ScheduleWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val savedIndex = currentState(intPreferencesKey("day_index"))
            val currentDayIndex = savedIndex ?: getTodayIndex()
            val dayName = daysOfWeek[currentDayIndex % daysOfWeek.size]
            
            val currentWeek = getCurrentWeekType()
            val allLessons = rawSchedule[dayName] ?: emptyList()
            val filteredLessons = allLessons.filter { it.weekType == "ALL" || it.weekType == currentWeek }

            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(Color(0xFF1E1E1E))
                    .padding(12.dp)
                    .clickable(actionStartActivity<MainActivity>())
            ) {
                Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "←",
                        style = TextStyle(fontSize = 18.sp, color = ColorProvider(Color.White)),
                        modifier = GlanceModifier.clickable {
                            updateAppWidgetState(context, id) { prefs ->
                                prefs[intPreferencesKey("day_index")] = (currentDayIndex - 1 + daysOfWeek.size) % daysOfWeek.size
                            }
                        }
                    )
                    Spacer(modifier = GlanceModifier.defaultWeight())
                    Text(
                        text = dayName,
                        style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color.White))
                    )
                    Spacer(modifier = GlanceModifier.defaultWeight())
                    Text(
                        text = "→",
                        style = TextStyle(fontSize = 18.sp, color = ColorProvider(Color.White)),
                        modifier = GlanceModifier.clickable {
                            updateAppWidgetState(context, id) { prefs ->
                                prefs[intPreferencesKey("day_index")] = (currentDayIndex + 1) % daysOfWeek.size
                            }
                        }
                    )
                }
                
                Spacer(modifier = GlanceModifier.height(8.dp))

                if (filteredLessons.isEmpty()) {
                     Text("Нет пар", style = TextStyle(fontSize = 12.sp, color = ColorProvider(Color.Gray)))
                } else {
                    filteredLessons.take(4).forEach { lesson ->
                        if (lesson.subject != "Окно") {
                            Row(modifier = GlanceModifier.fillMaxWidth().padding(vertical = 3.dp)) {
                                Text(
                                    text = lesson.time.replace("\n", " ").substringBefore(" "),
                                    style = TextStyle(fontSize = 12.sp, color = ColorProvider(Color.Gray)),
                                    modifier = GlanceModifier.width(50.dp)
                                )
                                Text(
                                    text = lesson.subject,
                                    style = TextStyle(fontSize = 12.sp, color = ColorProvider(Color.White)),
                                    modifier = GlanceModifier.defaultWeight()
                                )
                                Text(
                                    text = lesson.room,
                                    style = TextStyle(fontSize = 12.sp, color = ColorProvider(Color.Gray))
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
