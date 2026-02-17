package com.example.mad_exp_01

import android.util.Log
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.update

class MyViewModel : ViewModel() {

    // Checkbox
    private val _checkboxState = MutableStateFlow(false)
    val checkboxState: StateFlow<Boolean> = _checkboxState.asStateFlow()

    private val _checkboxText = MutableStateFlow("Checkbox is OFF")
    val checkboxText: StateFlow<String> = _checkboxText.asStateFlow()

    fun onCheckboxToggled(isChecked: Boolean) {
        _checkboxState.value = isChecked
        _checkboxText.value = if (isChecked) "Checkbox is ON" else "Checkbox is OFF"
        Log.d("MyViewModel", "Checkbox toggled: $isChecked")
    }

    // Radio Buttons
    private val _radioOptions = listOf("Option 1", "Option 2", "Option 3")
    val radioOptions: List<String> = _radioOptions

    private val _selectedRadioOption = MutableStateFlow(_radioOptions[0])
    val selectedRadioOption: StateFlow<String> = _selectedRadioOption.asStateFlow()

    fun onRadioOptionSelected(option: String) {
        _selectedRadioOption.value = option
        Log.d("MyViewModel", "Radio option selected: $option")
    }

    // Button
    private val _counter = MutableStateFlow(0)
    val counter: StateFlow<Int> = _counter.asStateFlow()

    fun incrementCounter() {
        _counter.update { it + 1 }
        Log.d("MyViewModel", "Counter incremented to: ${_counter.value}")
    }

    // Spinner (ExposedDropdownMenuBox)
    private val _colors = listOf(
        Pair("Blue", Color(0xFF1A1B26)), // Tokyo Night background
        Pair("Purple", Color(0xFFBB9AF7)), // Tokyo Night accent
        Pair("Cyan", Color(0xFF7AA2F7)) // Tokyo Night accent
    )
    val colors: List<Pair<String, Color>> = _colors

    private val _selectedColorIndex = MutableStateFlow(0)
    val selectedColor: StateFlow<Color> = MutableStateFlow(_colors[_selectedColorIndex.value].second).asStateFlow()
    val selectedColorName: StateFlow<String> = MutableStateFlow(_colors[_selectedColorIndex.value].first).asStateFlow()

    private val _expanded = MutableStateFlow(false)
    val expanded: StateFlow<Boolean> = _expanded.asStateFlow()

    fun onExpandedChange(isExpanded: Boolean) {
        _expanded.value = isExpanded
        Log.d("MyViewModel", "Spinner expanded state changed to: $isExpanded")
    }

    fun onColorSelected(index: Int) {
        _selectedColorIndex.value = index
        _expanded.value = false
        Log.d("MyViewModel", "Color selected: ${_colors[index].first}")
    }
}
