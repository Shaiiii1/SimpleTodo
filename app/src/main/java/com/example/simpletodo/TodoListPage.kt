package com.example.simpletodo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.text.SimpleDateFormat
import java.util.Locale


@Composable
fun TodoListPage(
    modifier: Modifier = Modifier,
    viewModel: TodoViewModel = viewModel()

) {

    val todoList by viewModel.todoList.observeAsState(emptyList())

    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = {
                viewModel.addTodo(inputText)
                inputText = ""
            }) {
                Text(text = "Add")
            }
        }

        if (todoList.isNotEmpty()) {
            LazyColumn(modifier = modifier.fillMaxSize()) {
                items(todoList) { todo ->
                    TodoItem(todo = todo,onDelete ={
                        viewModel.deleteTodo(todo.id)
                    })
                }
            }
        } else {
            Text(
                modifier = modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                text = "No items yet",
                fontSize = 16.sp
            )
        }




    }
}

@Composable
fun TodoItem(todo: Todo,onDelete: (Todo) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(all = 16.dp),
            verticalAlignment = Alignment.CenterVertically
    ) {
        Column ( modifier = Modifier.weight(1f)){
            val formattedDate = try {
                // Si createdAt est déjà au bon format
                val timestamp = java.sql.Timestamp.valueOf("${todo.createdAt} 00:00:00")
                SimpleDateFormat("HH:mm, dd/MM", Locale.ENGLISH).format(timestamp)
            } catch (e: Exception) {
                // Si jamais le format n'est pas correct
                todo.createdAt.toString()
            }

            Text(
                text = formattedDate,
                fontSize = 12.sp,
                color = Color.LightGray
            )


            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = todo.title,
                fontSize = 20.sp,
                color = Color.White
            )
        }
        IconButton(onClick ={onDelete(todo)}) {
            Icon(painter= painterResource(id=R.drawable.baseline_delete_24),
                contentDescription="Delete",
                tint=Color.White
            )

        }
    }
}

