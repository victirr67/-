package com.example.schedulewidget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                ScheduleApp()
            }
        }
    }
}

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun ScheduleApp() {
    val pagerState = rememberPagerState(initialPage = getTodayIndex(), pageCount = { daysOfWeek.size })
    val currentWeek = getCurrentWeekType()

    Scaffold(
        topBar = { 
            TopAppBar(
                title = { Text("Расписание (${currentWeek} неделя)", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1E1E1E), titleContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().background(Color(0xFF121212))) {
            HorizontalPager(state = pagerState) { page ->
                val dayName = daysOfWeek[page]
                val allLessons = rawSchedule[dayName] ?: emptyList()
                val filteredLessons = allLessons.filter { it.weekType == "ALL" || it.weekType == currentWeek }

                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Text(dayName, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    if (filteredLessons.isEmpty()) {
                        Text("Нет пар", color = Color.Gray)
                    } else {
                        filteredLessons.forEach { lesson ->
                            LessonCard(lesson)
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonCard(lesson: Lesson) {
    if (lesson.subject == "Окно") {
        Box(
            modifier = Modifier.fillMaxWidth().height(60.dp)
                .background(Color(0xFF1E1E1E), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Окно", color = Color.Gray, fontWeight = FontWeight.Medium)
        }
    } else {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(modifier = Modifier.padding(12.dp)) {
                Column(modifier = Modifier.width(60.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(lesson.num, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(lesson.time, fontSize = 12.sp, color = Color.Gray, textAlign = TextAlign.Center)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(lesson.subject, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(lesson.teacher, fontSize = 14.sp, color = Color(0xFF81C784))
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(lesson.room, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.align(Alignment.CenterVertically))
            }
        }
    }
}
