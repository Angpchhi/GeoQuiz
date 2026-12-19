package com.example.geoquiz

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geoquiz.ui.theme.GeoQuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeoQuizTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GeoQuizScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeoQuizScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val questions = listOf(
        Pair("Canberra is the capital of Australia.", true),
        Pair("The Pacific Ocean is larger than the Atlantic Ocean.", true),
        Pair("The Suez Canal connects the Red Sea and the Indian Ocean.", false),
        Pair("The source of the Nile River is in Egypt.", false),
        Pair("The Amazon River is the longest river in the Americas.", true),
        Pair("Lake Baikal is the world's oldest and deepest freshwater lake.", true)
    )

    var currentIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var isAnswered by remember { mutableStateOf(false) }

    val isLastQuestion = currentIndex == questions.lastIndex
    val hideNext = isAnswered && isLastQuestion

    val buttonShape = RoundedCornerShape(8.dp)
    val buttonColors = ButtonDefaults.buttonColors(
        containerColor = Color(0xFF6200EE),
        contentColor = Color.White
    )

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        CenterAlignedTopAppBar(
            title = { Text("GeoQuiz", color = Color.White) },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color(0xFF6200EE)
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = questions[currentIndex].first,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        val userAnswer = true
                        val isCorrect = userAnswer == questions[currentIndex].second

                        if (isCorrect) {
                            score++
                            Toast.makeText(context, "Правильно!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Неправильно!", Toast.LENGTH_SHORT).show()
                        }

                        isAnswered = true

                        if (isLastQuestion) {
                            Toast.makeText(
                                context,
                                "Ваш результат: $score из ${questions.size}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                    enabled = !isAnswered,
                    shape = buttonShape,
                    colors = buttonColors,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .width(120.dp)
                        .height(56.dp)
                        .alpha(if (isAnswered) 0f else 1f)
                ) {
                    Text("TRUE")
                }

                Button(
                    onClick = {
                        val userAnswer = false
                        val isCorrect = userAnswer == questions[currentIndex].second

                        if (isCorrect) {
                            score++
                            Toast.makeText(context, "Правильно!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Неправильно!", Toast.LENGTH_SHORT).show()
                        }

                        isAnswered = true

                        if (isLastQuestion) {
                            Toast.makeText(
                                context,
                                "Ваш результат: $score из ${questions.size}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                    enabled = !isAnswered,
                    shape = buttonShape,
                    colors = buttonColors,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .width(120.dp)
                        .height(56.dp)
                        .alpha(if (isAnswered) 0f else 1f)
                ) {
                    Text("FALSE")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (currentIndex < questions.lastIndex) {
                        currentIndex++
                        isAnswered = false
                    }
                },
                enabled = !hideNext,
                shape = buttonShape,
                colors = buttonColors,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .align(Alignment.End)
                    .width(120.dp)
                    .height(56.dp)
                    .alpha(if (hideNext) 0f else 1f)
            ) {
                Text("NEXT  >")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GeoQuizPreview() {
    GeoQuizTheme {
        GeoQuizScreen()
    }
}