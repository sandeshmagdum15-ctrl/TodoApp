package com.example.todoapp.ui.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.Data.Room_database.TaskItem
import com.example.todoapp.ui.theme.DarkGrey
import com.example.todoapp.ui.theme.Grey


@Composable
fun TodoItem(
    item: TaskItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCheckChange: (Boolean) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (item.isDone) Color.LightGray.copy(0.5f) else Color.White
        ),
        border = BorderStroke(1.dp, Grey)


    )
    {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically

        ) {
            IconButton(
                onClick = { onCheckChange(!item.isDone) }
            ) {
                Icon(
                    imageVector =
                        if (item.isDone) Icons.Filled.CheckCircle
                        else Icons.Default.RadioButtonUnchecked,
                    contentDescription = if (item.isDone) "Mark task incomplete" else "Mark task complete",
                    modifier = Modifier.size(24.dp),
                    tint = if (item.isDone) Color.DarkGray.copy(0.8f) else Grey
                )
            }
            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = item.taskName,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f),
                color = if (item.isDone) Grey else DarkGrey,
                textDecoration = if (item.isDone) TextDecoration.LineThrough else null
            )

            Row {
                IconButton(
                    onClick = onEditClick
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Task",
                        tint = Grey,
                        modifier = Modifier.size(24.dp)
                    )
                }

                IconButton(
                    onClick = onDeleteClick
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete Task",
                        tint = Grey,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}