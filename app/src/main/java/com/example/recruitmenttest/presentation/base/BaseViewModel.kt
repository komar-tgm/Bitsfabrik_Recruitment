package com.example.recruitmenttest.presentation.base;

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * BaseViewModel for MVI handling which provides the basic functions and components to prevent boilerplate for every sub-viewmodel
 * every viewmodel should provide only one state to its screen
 * effects should be collected inside the screens
 * intents should be triggered from screens and handled inside of viewmodel
 */
abstract class BaseViewModel<State, Intent, Event>(initialState: State) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = Channel<Event>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    abstract fun handleIntent(intent: Intent)

    protected fun setState(reducer: State.() -> State) {
        _state.value = _state.value.reducer()
    }

    protected fun sendEffect(effect: Event) {
        viewModelScope.launch { _effect.send(effect) }
    }
}