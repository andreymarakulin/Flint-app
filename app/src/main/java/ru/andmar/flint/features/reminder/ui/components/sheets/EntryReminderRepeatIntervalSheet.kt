package ru.andmar.flint.features.reminder.ui.components.sheets

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.ModalSheetItem
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.reminder.ui.components.ReminderAction
import ru.andmar.flint.ui.DefaultMenuItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryReminderRepeatIntervalSheet(
    sheetState: SheetState,
    onChoice: (String) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = onDismiss
    ) {
        reminderRepeatIntervalSheetItems.forEach { title ->
            Card(
                onClick = {
                    onChoice(title)
                    onDismiss()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .padding(vertical = 5.dp)
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .padding(start = 5.dp, end = 10.dp)
                )
            }
        }
    }
}

val reminderRepeatIntervalSheetItems = listOf(
    "Каждый час",
    "Каждый день",
    "Каждую неделю",
    "Каждый месяц",
    "Каждый год"
)