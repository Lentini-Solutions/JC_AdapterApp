package com.example.jc_listapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jc_listapp.ui.theme.JC_ListAppTheme

@Preview(showBackground = true)
@Composable
private fun LocalPreview(){
    JC_ListAppTheme {
        MySpinner()
    }
}

@Composable
fun MySpinner(modifier: Modifier = Modifier, label: String = "", items: List<String> = listOf()){

    var selectedText by remember { mutableStateOf("") }
    var isExpanded by remember { mutableStateOf(false) }

    Column(modifier
        .padding(top = 8.dp)
    ) {
        OutlinedTextField(
            value = selectedText,
            onValueChange = { selectedText = it },
            //this prop allow to work how select
            enabled = false,
            label = {
                Text(text = label)
            },
            modifier = modifier
                .clickable{ isExpanded = true },
            //this props show component how enabled
            colors = TextFieldDefaults.colors(
                disabledContainerColor = Color.Transparent,
                disabledIndicatorColor = TextFieldDefaults.colors().unfocusedIndicatorColor,
                disabledTextColor = TextFieldDefaults.colors().unfocusedTextColor,
                disabledLabelColor = TextFieldDefaults.colors().unfocusedLabelColor,
                disabledTrailingIconColor = TextFieldDefaults.colors().unfocusedTrailingIconColor
            ),
            trailingIcon = {
                Icon(Icons.Default.ArrowDropDown, contentDescription = null)
            }
        )
        DropdownMenu(expanded = isExpanded, onDismissRequest = { isExpanded = false }) {
            items.forEach {
                DropdownMenuItem(
                    onClick = {
                        isExpanded = false
                        selectedText = it
                    },
                    text = { Text(text = it) }
                )
            }
        }
    }

}