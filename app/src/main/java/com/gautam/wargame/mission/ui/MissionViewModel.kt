package com.gautam.wargame.mission.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gautam.wargame.mission.data.MissionRepository
import com.gautam.wargame.mission.data.model.Mission
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MissionViewModel @Inject constructor(
    private val missionRepository: MissionRepository
): ViewModel() {

    private val _missions = MutableStateFlow<List<Mission>>(emptyList())
    val missions: StateFlow<List<Mission>> = _missions

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _missionSavedSuccessfully = MutableStateFlow(false)
    val missionSavedSuccessfully: StateFlow<Boolean> = _missionSavedSuccessfully

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadMissions() {
        _isLoading.value = true
        _error.value = null

        viewModelScope.launch {
            val result = missionRepository.getMissions()
            result
                .onSuccess {
                    _missions.value = it
                }
                .onFailure {
                    _error.value = it.message
                }
            _isLoading.value = false
        }
    }

    fun createMission(mission: Mission) {
        _isLoading.value = true
        _error.value = null

        viewModelScope.launch {
            val result = missionRepository.createMission(mission)
            result
                .onSuccess {
                    _missions.value = _missions.value + it
                    _missionSavedSuccessfully.value = true
                }
                .onFailure {
                    _error.value = it.message
                }
            _isLoading.value = false
        }
    }
}