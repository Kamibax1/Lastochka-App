package com.example.front.presentation.view.homeScreen.common.searchRouteCard

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.front.R
import com.example.front.ui.theme.appColors
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateField(
    dateIso: String,
    onChange: (String) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }
    val date = remember(dateIso) { LocalDate.parse(dateIso) }
    val label = remember(date) { date.format(DateTimeFormatter.ofPattern("d MMMM", Locale.forLanguageTag("ru"))) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.appColors.soft, RoundedCornerShape(16.dp))
            .clickable { showPicker = true }
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_calendary),
            contentDescription = null,
            modifier = Modifier.size(22.dp),
            tint = MaterialTheme.appColors.accent
        )
        Column {
            Text("Дата поездки", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.appColors.muted)
            Text(label, style = MaterialTheme.typography.titleSmall)
        }
        if (showPicker) {
            val todayMillis = LocalDate.now().atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
            val state = rememberDatePickerState(
                initialSelectedDateMillis = date.atStartOfDay(ZoneOffset.UTC).toInstant()
                    .toEpochMilli(),
                selectableDates = object : SelectableDates {
                    override fun isSelectableDate(utcTimeMillis: Long) =
                        utcTimeMillis >= todayMillis
                },
            )
            DatePickerDialog(
                onDismissRequest = { showPicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        state.selectedDateMillis?.let {
                            onChange(
                                Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate()
                                    .toString()
                            )
                        }
                        showPicker = false
                    }) { Text("ОК") }
                },
                dismissButton = { TextButton(onClick = { showPicker = false }) { Text("Отмена") } },
            ) { DatePicker(state = state) }
        }
    }
}