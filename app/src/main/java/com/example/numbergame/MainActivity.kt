package com.example.numbergame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.numbergame.ui.theme.NumberGameTheme
import kotlin.random.Random
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NumberGameTheme {
                GuessingGameScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GuessingGameScreen() {
    var answer by remember { mutableIntStateOf(Random.nextInt(from = 1, until = 101)) }
    var attempts by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf("1~100 사이 숫자를 맞춰보세요") }
    var isSolved by remember { mutableStateOf(false) }

    fun reset() {
        answer = Random.nextInt(from = 1, until = 101)
        attempts = 0
        input = ""
        hint = "새 게임 시작! 숫자를 입력해보세요"
        isSolved = false
    }

    fun submit() {
        val guess = input.trim().toIntOrNull()
        if (guess == null) {
            hint = "숫자만 입력해주세요"
            return
        }
        if (guess !in 1..100) {
            hint = "1~100 사이로 입력해주세요"
            return
        }

        attempts += 1
        when {
            guess < answer -> hint = "UP  ·  더 큰 숫자예요"
            guess > answer -> hint = "DOWN  ·  더 작은 숫자예요"
            else -> {
                hint = "정답  ·  $attempts 번 만에 성공!"
                isSolved = true
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Number Game",
                        fontWeight = FontWeight.SemiBold,
                    )
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(horizontal = 18.dp),
            contentAlignment = Alignment.Center,
        ) {
            val cardMaxWidth: Dp = 420.dp

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(
                        text = "1~100",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                    )
                    Text(
                        text = hint,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 28.sp,
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Pill(
                            text = "시도 $attempts",
                        )
                        if (input.toIntOrNull() != null && !isSolved) {
                            val guess = input.toIntOrNull() ?: 0
                            val distance = abs(answer - guess)
                            val label = when {
                                guess !in 1..100 -> "범위 밖"
                                distance >= 40 -> "멀어요"
                                distance >= 20 -> "가까워요"
                                distance >= 10 -> "아주 가까워요"
                                else -> "거의!"
                            }
                            Pill(
                                text = label,
                                emphasis = true,
                            )
                        }
                    }

                    OutlinedTextField(
                        value = input,
                        onValueChange = { newValue ->
                            input = newValue.filter { it.isDigit() }.take(3)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("숫자 입력") },
                        placeholder = { Text("예: 37") },
                        singleLine = true,
                        enabled = !isSolved,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done,
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { submit() },
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            cursorColor = MaterialTheme.colorScheme.primary,
                        ),
                        supportingText = {
                            Text(
                                text = if (isSolved) "다시하기를 눌러 새 게임을 시작하세요" else "입력 후 확인을 누르세요",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                    )

                    Spacer(Modifier.height(2.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Button(
                            onClick = { submit() },
                            enabled = !isSolved,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                        ) {
                            Text("확인", fontWeight = FontWeight.SemiBold)
                        }
                        Button(
                            onClick = { reset() },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                            ),
                        ) {
                            Text("다시하기", fontWeight = FontWeight.SemiBold)
                        }
                    }

                    if (isSolved) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "정답: $answer",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Pill(
    text: String,
    emphasis: Boolean = false,
) {
    val bg = if (emphasis) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (emphasis) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = Modifier
            .background(bg, shape = RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = fg,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
        )
    }
}

