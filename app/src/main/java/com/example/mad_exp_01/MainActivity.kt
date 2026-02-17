package com.example.mad_exp_01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mad_exp_01.ui.theme.MAD_EXP_01Theme

class MainActivity : ComponentActivity() {
    private val viewModel: MyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MAD_EXP_01Theme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MyViewModel) {
    val checkboxState by viewModel.checkboxState.collectAsState()
    val checkboxText by viewModel.checkboxText.collectAsState()
    val selectedRadioOption by viewModel.selectedRadioOption.collectAsState()
    val counter by viewModel.counter.collectAsState()
    val selectedColor by viewModel.selectedColor.collectAsState()
    val selectedColorName by viewModel.selectedColorName.collectAsState()
    val expanded by viewModel.expanded.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Checkbox
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checkboxState,
                    onCheckedChange = { viewModel.onCheckboxToggled(it) },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.primary,
                        uncheckedColor = MaterialTheme.colorScheme.secondary
                    )
                )
                Text(text = checkboxText, color = MaterialTheme.colorScheme.onBackground)
            }

            // Radio Buttons
            Column {
                viewModel.radioOptions.forEach { option ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (option == selectedRadioOption),
                            onClick = { viewModel.onRadioOptionSelected(option) },
                            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                        )
                        Text(text = option, color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }

            // Button
            Button(
                onClick = { viewModel.incrementCounter() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text(text = "Counter: $counter")
            }

            // Spinner (ExposedDropdownMenuBox)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { viewModel.onExpandedChange(it) }
            ) {
                OutlinedTextField(
                    value = selectedColorName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Color") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable),
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.secondary
                    )
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { viewModel.onExpandedChange(false) }
                ) {
                    viewModel.colors.forEachIndexed { index, colorPair ->
                        DropdownMenuItem(
                            text = { Text(text = colorPair.first) },
                            onClick = { viewModel.onColorSelected(index) }
                        )
                    }
                }
            }

            // Color block
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(selectedColor)
            )
        }
    }
}
