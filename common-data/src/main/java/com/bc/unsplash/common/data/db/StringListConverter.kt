package com.bc.unsplash.common.data.db

import androidx.room.TypeConverter
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

internal class StringListConverter {

    @TypeConverter
    fun fromList(value: List<String>): String = json.encodeToString(serializer, value)

    @TypeConverter
    fun toList(value: String): List<String> = json.decodeFromString(serializer, value)

    private companion object {
        val json = Json { ignoreUnknownKeys = true }
        val serializer = ListSerializer(String.serializer())
    }
}