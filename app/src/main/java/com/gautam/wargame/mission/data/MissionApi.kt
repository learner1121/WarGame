package com.gautam.wargame.mission.data

import com.gautam.wargame.mission.data.model.Mission
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface MissionApi{


    @POST("api/missions")
    suspend fun createMission(
        @Body mission: Mission
    ): Mission

    @GET("api/missions")
    suspend fun getMissions():List<Mission>
}