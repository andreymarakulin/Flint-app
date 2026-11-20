package ru.andmar.flint.features.note.ui.components.cards

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.andmar.flint.R
import ru.andmar.flint.features.note.domain.model.NoteDetails

@Composable
fun DetailsNoteDetailsTitleCard(
    noteDetails: NoteDetails,
    onClickEditNote: (NoteDetails) -> Unit,
    onClickDeleteLabel: (NoteDetails) -> Unit
) {
    if (noteDetails.title.isNotBlank()) {
        Card(
            onClick = { onClickEditNote(noteDetails) },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .border(
                    width = 3.dp,
                    shape = RoundedCornerShape(20.dp),
                    color = if (noteDetails.highlight) {
                        MaterialTheme.colorScheme.primary
                    } else Color.Transparent
                )
        ) {
            /*
            AnimatedContent(isEditNoteTitle.value) { state ->
                if (state) {
                    DefaultTextField(
                        value = noteDetailsState.noteDetails.title,
                        maxLiens = 1,
                        label = stringResource(R.string.title_label),
                    ) { onActions(DetailsActions.)updateNoteDetails(noteDetails.copy(title = it)) }
                }
            }

             */
            Text(
                text = noteDetails.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                overflow = TextOverflow.Ellipsis,
                textDecoration = if (noteDetails.done) {
                    TextDecoration.LineThrough
                } else TextDecoration.None,
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .padding(vertical = 10.dp)
            )
        }
    }
}