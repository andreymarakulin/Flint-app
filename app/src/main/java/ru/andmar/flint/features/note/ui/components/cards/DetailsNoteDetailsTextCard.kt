package ru.andmar.flint.features.note.ui.components.cards

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.andmar.flint.features.note.domain.model.NoteDetails

@Composable
fun DetailsNoteDetailsTextCard(
    noteDetails: NoteDetails,
    onClickEditNote: (NoteDetails) -> Unit
) {
    if (noteDetails.text.isNotBlank()) {
        Card(
            onClick = { onClickEditNote(noteDetails) },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text(
                text = noteDetails.text,
                fontSize = 13.sp,
                overflow = TextOverflow.Ellipsis,
                textDecoration = if (noteDetails.done) {
                    TextDecoration.LineThrough
                } else TextDecoration.None,
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .padding(bottom = 5.dp)
            )
        }
    }
}