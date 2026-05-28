package com.dma.studentapplication.database

import androidx.room.TypeConverter
import com.dma.studentapplication.model.UserAnswer
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    @TypeConverter
    fun fromUserAnswerList(value: List<UserAnswer>): String {
        return Json.encodeToString(value)
    }

    @TypeConverter
    fun toUserAnswerList(value: String): List<UserAnswer> {
        return Json.decodeFromString(value)
    }
}
