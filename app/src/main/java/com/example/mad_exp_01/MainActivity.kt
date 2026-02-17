package com.example.mad_exp_01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.MenuAnchorType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mad_exp_01.ui.theme.MAD_EXP_01Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MAD_EXP_01Theme {
                ExperimentScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExperimentScreen(viewModel: MainViewModel) {
    val agreeToTerms by viewModel.agreeToTerms.collectAsState()
    val selectedPriority by viewModel.selectedPriority.collectAsState()
    val counter by viewModel.counter.collectAsState()
    val selectedColor by viewModel.selectedColor.collectAsState()
    val selectedColorName by viewModel.selectedColorName.collectAsState()
    val isColorMenuExpanded by viewModel.isColorMenuExpanded.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Checkbox
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = agreeToTerms,
                        onCheckedChange = { viewModel.onAgreeToTermsChanged(it) }
                    )
                    Text("Agree to Terms")
                }
                Text(if (agreeToTerms) "You have agreed to the terms." else "Please agree to the terms.")
            }

            // Radio Buttons
            Column {
                viewModel.priorityOptions.forEach { priority ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedPriority == priority),
                            onClick = {
                                viewModel.onPrioritySelected(priority)
                                scope.launch {
                                    snackbarHostState.showSnackbar("Priority set to $priority")
                                }
                            }
                        )
                        Text(text = priority)
                    }
                }
            }

            // Button
            Button(onClick = { viewModel.onIncrementCounter() }) {
                Text(text = "Increment Counter: $counter")
            }

            // Spinner (Color Picker)
            ExposedDropdownMenuBox(
                expanded = isColorMenuExpanded,
                onExpandedChange = { viewModel.onColorMenuExpandedChanged(it) }
            ) {
                OutlinedTextField(
                    value = selectedColorName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Color") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isColorMenuExpanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryEditable)
                )
                ExposedDropdownMenu(
                    expanded = isColorMenuExpanded,
                    onDismissRequest = { viewModel.onColorMenuExpandedChanged(false) }
                ) {
                    viewModel.colors.forEachIndexed { index, colorPair ->
                        DropdownMenuItem(
                            text = { Text(text = colorPair.first) },
                            onClick = { viewModel.onColorSelected(index) }
                        )
                    }
                }
            }

            // Color Box
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(selectedColor)
            )
        }
    }
}
