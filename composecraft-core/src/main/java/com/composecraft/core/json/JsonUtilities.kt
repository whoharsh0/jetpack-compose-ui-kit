package com.composecraft.core.json

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object JsonUtilities {
    val gson = Gson()

    inline fun <reified T> toJson(value: T): String = gson.toJson(value)

    inline fun <reified T> fromJson(json: String): T? = runCatching {
        gson.fromJson(json, T::class.java)
    }.getOrNull()

    inline fun <reified T> fromJsonList(json: String): List<T> {
        val type = object : TypeToken<List<T>>() {}.type
        return runCatching { gson.fromJson<List<T>>(json, type) }.getOrDefault(emptyList())
    }

    fun prettyPrint(json: String): String = runCatching {
        val map = gson.fromJson(json, Map::class.java)
        gson.toJson(map)
    }.getOrDefault(json)

    fun isValidJson(json: String): Boolean = runCatching {
        gson.fromJson(json, Any::class.java)
        true
    }.getOrDefault(false)

    fun mergeJsonObjects(base: Map<String, Any?>, overlay: Map<String, Any?>): Map<String, Any?> =
        base + overlay
}
