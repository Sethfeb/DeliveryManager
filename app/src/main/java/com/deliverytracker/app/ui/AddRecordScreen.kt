package com.deliverytracker.app.ui

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.deliverytracker.app.data.Platform
import com.deliverytracker.app.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun AddRecordScreen(viewModel: MainViewModel) {
    var platform by remember { mutableStateOf(Platform.BAEMIN) }
    var dateMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var incomeInput by remember { mutableStateOf("") }
    var distanceInput by remember { mutableStateOf("") }
    var countInput by remember { mutableStateOf("") }
    var memoInput by remember { mutableStateOf("") }
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Text(
            text = "기록 추가",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface, contentColor = MaterialTheme.colorScheme.onSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("플랫폼", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = platform == Platform.BAEMIN,
                        onClick = { platform = Platform.BAEMIN }
                    )
                    Text("배민커넥트", modifier = Modifier.padding(end = 16.dp))
                    RadioButton(
                        selected = platform == Platform.COUPANG,
                        onClick = { platform = Platform.COUPANG }
                    )
                    Text("쿠팡")
                }
                Spacer(modifier = Modifier.height(8.dp))
                val dateStr = SimpleDateFormat("yyyy년 MM월 dd일", Locale.KOREA).format(java.util.Date(dateMillis))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("날짜: $dateStr", style = MaterialTheme.typography.bodyLarge)
                    Button(
                        onClick = {
                            val cal = Calendar.getInstance().apply { timeInMillis = dateMillis }
                            DatePickerDialog(
                                context,
                                { _, y, m, d ->
                                    cal.set(Calendar.YEAR, y)
                                    cal.set(Calendar.MONTH, m)
                                    cal.set(Calendar.DAY_OF_MONTH, d)
                                    dateMillis = cal.timeInMillis
                                },
                                cal.get(Calendar.YEAR),
                                cal.get(Calendar.MONTH),
                                cal.get(Calendar.DAY_OF_MONTH)
                            ).show()
                        }
                    ) { Text("날짜 선택") }
                }
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = incomeInput,
                    onValueChange = { incomeInput = it.filter { c -> c.isDigit() } },
                    label = { Text("수입 (원)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = distanceInput,
                    onValueChange = { distanceInput = it.filter { c -> c.isDigit() || c == '.' } },
                    label = { Text("이동 거리 (km)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = countInput,
                    onValueChange = { countInput = it.filter { c -> c.isDigit() } },
                    label = { Text("배달 건수") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = memoInput,
                    onValueChange = { memoInput = it },
                    label = { Text("메모 (선택)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        val income = incomeInput.toIntOrNull() ?: 0
                        val distance = distanceInput.toDoubleOrNull() ?: 0.0
                        val count = countInput.toIntOrNull() ?: 0
                        if (income <= 0 && distance <= 0.0 && count <= 0) {
                            Toast.makeText(context, "수입, 거리, 건수 중 하나 이상 입력해 주세요.", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        viewModel.addRecord(
                            platform = platform,
                            dateMillis = dateMillis,
                            incomeWon = income,
                            distanceKm = distance,
                            deliveryCount = count,
                            memo = memoInput.trim()
                        )
                        incomeInput = ""
                        distanceInput = ""
                        countInput = ""
                        memoInput = ""
                        Toast.makeText(context, "저장되었습니다.", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("저장")
                }
            }
        }
    }
}
