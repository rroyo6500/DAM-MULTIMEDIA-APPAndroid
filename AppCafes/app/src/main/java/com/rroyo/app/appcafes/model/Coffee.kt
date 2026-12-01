package com.rroyo.app.appcafes.model

import com.rroyo.app.appcafes.enums.Region

data class Coffee(
    var name: String,
    var region: Region,
    var score: Int = 0,
    var aromaticNotes: String = "",
    var productor: String
)