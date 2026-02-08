package com.gautam.wargame.mission.data

import com.gautam.wargame.mission.data.model.Mission
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MissionRepository @Inject constructor(
    private val api: MissionApi
) {
    suspend fun createMission(mission: Mission): Result<Mission> =
        withContext(Dispatchers.IO){
            try {
                val response = api.createMission(mission)
                Result.success(response)
            }catch (e: Exception){
                Result.failure(e)
            }
        }

    suspend fun getMissions(): Result<List<Mission>> =
        withContext(Dispatchers.IO) {
            try {
                val response = api.getMissions()
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}