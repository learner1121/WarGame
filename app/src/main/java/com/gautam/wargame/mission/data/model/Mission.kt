package com.gautam.wargame.mission.data.model

import com.google.gson.annotations.SerializedName

data class Mission(
    @SerializedName("_id")
    val id: String? = null,

    val title: String,
    val missionType: String,      // ATTACK | DEFEND | SCOUT
    val terrain: String,          // PLAIN | FOREST | MOUNTAIN
    val troopCount: Int,
    val enemyStrength: Int,

    val resourcesUsed: ResourcesUsed,

    val successProbability: Double? = null,
    val outcome: String? = null,  // SUCCESS | FAILURE | PENDING
    val createdAt: String? = null
)

data class ResourcesUsed(
    val ammo:Int,
    val fuel:Int,
    val food:Int
)