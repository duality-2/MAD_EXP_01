package com.example.mad_exp_01

import android.util.Log
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {

    // Checkbox
    private val _agreeToTerms = MutableStateFlow(false)
    val agreeToTerms: StateFlow<Boolean> = _agreeToTerms.asStateFlow()

    fun onAgreeToTermsChanged(isChecked: Boolean) {
        _agreeToTerms.value = isChecked
        Log.d("Experiment", "Checkbox toggled: $isChecked")
    }

    // Radio Buttons
    val priorityOptions = listOf("Low", "Medium", "High")
    private val _selectedPriority = MutableStateFlow(priorityOptions[0])
    val selectedPriority: StateFlow<String> = _selectedPriority.asStateFlow()

    fun onPrioritySelected(priority: String) {
        _selectedPriority.value = priority
        Log.d("Experiment", "Priority selected: $priority")
    }

    // Button
    private val _counter = MutableStateFlow(0)
    val counter: StateFlow<Int> = _counter.asStateFlow()

    fun onIncrementCounter() {
        _counter.update { it + 1 }
        Log.d("Experiment", "Counter incremented to: ${_counter.value}")
    }

    // Spinner
    val colors = listOf(
        "Red" to Color.Red,
        "Blue" to Color.Blue,
        "Green" to Color.Green,
        "Magenta" to Color.Magenta
    )
    private val _selectedColor = MutableStateFlow(colors[0].second)
    val selectedColor: StateFlow<Color> = _selectedColor.asStateFlow()

    private val _selectedColorName = MutableStateFlow(colors[0].first)
    val selectedColorName: StateFlow<String> = _selectedColorName.asStateFlow()

    private val _isColorMenuExpanded = MutableStateFlow(false)
    val isColorMenuExpanded: StateFlow<Boolean> = _isColorMenuExpanded.asStateFlow()

    fun onColorSelected(index: Int) {
        _selectedColor.value = colors[index].second
        _selectedColorName.value = colors[index].first
        _isColorMenuExpanded.value = false
        Log.d("Experiment", "Color selected: ${colors[index].first}")
    }

    fun onColorMenuExpandedChanged(isExpanded: Boolean) {
        _isColorMenuExpanded.value = isExpanded
    }
}
