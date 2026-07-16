package com.composecraft.catalog.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.composecraft.core.byte.ByteUtilities
import com.composecraft.core.collection.CollectionUtilities.chunkSafe
import com.composecraft.core.collection.CollectionUtilities.distinctByLast
import com.composecraft.core.collection.CollectionUtilities.findDuplicates
import com.composecraft.core.collection.CollectionUtilities.groupSortedBy
import com.composecraft.core.collection.CollectionUtilities.mergeWith
import com.composecraft.core.collection.CollectionUtilities.nullIfEmpty
import com.composecraft.core.collection.CollectionUtilities.removeAtSafe
import com.composecraft.core.collection.CollectionUtilities.replaceAt
import com.composecraft.core.collection.CollectionUtilities.rotate
import com.composecraft.core.collection.CollectionUtilities.safeGet
import com.composecraft.core.collection.CollectionUtilities.secondOrNull
import com.composecraft.core.collection.CollectionUtilities.swap
import com.composecraft.core.color.ColorUtilities
import com.composecraft.core.compose.ComposeUtilities
import com.composecraft.core.compose.ComposeUtilities.orFalse
import com.composecraft.core.coroutines.CoroutineUtilities
import com.composecraft.core.email.EmailUtilities
import com.composecraft.core.format.FormatUtilities
import com.composecraft.core.geo.GeoPoint
import com.composecraft.core.geo.GeoUtilities
import com.composecraft.core.id.IdUtilities
import com.composecraft.core.json.JsonUtilities
import com.composecraft.core.lorem.LoremUtilities
import com.composecraft.core.math.NumberUtilities
import com.composecraft.core.network.NetworkUtilities
import com.composecraft.core.paging.PagingUtilities
import com.composecraft.core.random.RandomUtilities
import com.composecraft.core.result.ApiResult
import com.composecraft.core.result.fold
import com.composecraft.core.result.getOrDefault
import com.composecraft.core.result.isError
import com.composecraft.core.result.isLoading
import com.composecraft.core.result.isSuccess
import com.composecraft.core.result.mapResource
import com.composecraft.core.result.toResourceState
import com.composecraft.core.security.SecurityUtilities
import com.composecraft.core.state.ResourceState
import com.composecraft.core.text.StringUtilities
import com.composecraft.core.time.DateTimeUtilities
import com.composecraft.core.validation.ValidationUtilities
import com.composecraft.core.version.VersionUtilities

@Composable
fun CoreUtilitiesPreview(componentId: String) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = componentId.removePrefix("core_").replace('_', ' '),
            style = MaterialTheme.typography.titleSmall,
        )
        Text(
            text = demoOutput(componentId),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private fun demoOutput(id: String): String = when (id) {
    "core_string_capitalize" -> StringUtilities.capitalize("hello world")
    "core_string_capitalize_words" -> StringUtilities.capitalizeWords("hello world")
    "core_string_truncate" -> StringUtilities.truncate("ComposeCraft utilities library", 20)
    "core_string_slugify" -> StringUtilities.slugify("Hello World!")
    "core_string_initials" -> StringUtilities.initials("Alex Morgan")
    "core_string_remove_whitespace" -> StringUtilities.removeExtraWhitespace("  too   many  ")
    "core_string_word_count" -> StringUtilities.wordCount("one two three").toString()
    "core_string_reverse" -> StringUtilities.reverse("Compose")
    "core_string_contains_ignore_case" -> StringUtilities.containsIgnoreCase("Hello", "HEL").toString()
    "core_string_pad_center" -> "'${StringUtilities.padCenter("Hi", 8)}'"
    "core_string_is_blank" -> StringUtilities.isBlankOrEmpty("  ").toString()
    "core_string_or_default" -> StringUtilities.orDefault("", "N/A")
    "core_string_repeat_safe" -> StringUtilities.repeatSafe("-", 5)
    "core_string_remove_prefix_ic" -> StringUtilities.removePrefixIgnoreCase("PreFixValue", "prefix")
    "core_string_camel_to_snake" -> StringUtilities.camelToSnake("myVarName")
    "core_number_clamp_int" -> NumberUtilities.clamp(150, 0, 100).toString()
    "core_number_clamp_float" -> NumberUtilities.clamp(1.5f, 0f, 1f).toString()
    "core_number_lerp" -> NumberUtilities.lerp(0f, 100f, 0.25f).toString()
    "core_number_round_to" -> NumberUtilities.roundTo(3.14159, 2).toString()
    "core_number_format_compact" -> NumberUtilities.formatCompact(2_500_000)
    "core_number_is_between" -> NumberUtilities.isBetween(5, 1, 10).toString()
    "core_number_percent_of" -> NumberUtilities.percentOf(25.0, 100.0).toString()
    "core_number_to_percentage" -> NumberUtilities.toPercentage(42.5)
    "core_number_average" -> NumberUtilities.average(listOf(2.0, 4.0, 6.0)).toString()
    "core_number_median" -> NumberUtilities.median(listOf(1, 3, 9)).toString()
    "core_number_map_range" -> NumberUtilities.mapRange(50f, 0f, 100f, 0f, 1f).toString()
    "core_number_is_even" -> NumberUtilities.isEven(4).toString()
    "core_number_is_odd" -> NumberUtilities.isOdd(7).toString()
    "core_list_safe_get" -> listOf("a", "b", "c").safeGet(5)?.toString() ?: "null"
    "core_list_swap" -> listOf(1, 2, 3).swap(0, 2).toString()
    "core_list_null_if_empty" -> emptyList<String>().nullIfEmpty()?.toString() ?: "null"
    "core_list_rotate" -> listOf(1, 2, 3, 4).rotate(1).toString()
    "core_list_find_duplicates" -> listOf(1, 2, 2, 3).findDuplicates().toString()
    "core_list_distinct_by_last" -> listOf("a" to 1, "a" to 2).distinctByLast { it.first }.toString()
    "core_list_chunk_safe" -> listOf(1, 2, 3, 4, 5).chunkSafe(2).toString()
    "core_list_partition_by" -> listOf(1, 2, 3, 4).partition { it % 2 == 0 }.toString()
    "core_map_merge_with" -> mapOf("a" to 1).mergeWith(mapOf("b" to 2)).toString()
    "core_list_group_sorted" -> listOf("b", "a", "b").groupSortedBy { it }.toString()
    "core_list_second_or_null" -> listOf(10, 20).secondOrNull().toString()
    "core_list_replace_at" -> listOf(1, 2, 3).replaceAt(1, 99).toString()
    "core_list_remove_at_safe" -> listOf(1, 2, 3).removeAtSafe(1).toString()
    "core_date_is_today" -> DateTimeUtilities.isToday(System.currentTimeMillis()).toString()
    "core_date_is_yesterday" -> DateTimeUtilities.isYesterday(System.currentTimeMillis() - 86_400_000).toString()
    "core_date_is_same_day" -> DateTimeUtilities.isSameDay(System.currentTimeMillis(), System.currentTimeMillis()).toString()
    "core_date_start_of_day" -> DateTimeUtilities.startOfDay(System.currentTimeMillis()).toString()
    "core_date_end_of_day" -> DateTimeUtilities.endOfDay(System.currentTimeMillis()).toString()
    "core_date_days_between" -> DateTimeUtilities.daysBetween(0, 86_400_000 * 3).toString()
    "core_date_add_days" -> DateTimeUtilities.addDays(System.currentTimeMillis(), 7).toString()
    "core_date_add_hours" -> DateTimeUtilities.addHours(System.currentTimeMillis(), 2).toString()
    "core_date_format_iso" -> DateTimeUtilities.formatIso(System.currentTimeMillis())
    "core_date_parse_iso" -> DateTimeUtilities.parseIsoOrNull("2026-01-01T00:00:00.000Z")?.toString() ?: "null"
    "core_date_age" -> DateTimeUtilities.ageFromBirthday(System.currentTimeMillis() - 946_684_800_000L).toString()
    "core_date_format_duration" -> DateTimeUtilities.formatDurationMillis(3_661_000)
    "core_date_is_future" -> DateTimeUtilities.isFuture(System.currentTimeMillis() + 60_000).toString()
    "core_date_is_past" -> DateTimeUtilities.isPast(System.currentTimeMillis() - 60_000).toString()
    "core_format_decimal" -> FormatUtilities.formatDecimal(3.14159, 2)
    "core_format_pluralize" -> FormatUtilities.pluralize(3, "item")
    "core_format_file_size" -> FormatUtilities.formatFileSize(1_048_576)
    "core_format_mask_email" -> FormatUtilities.maskEmail("user@mail.com")
    "core_valid_url" -> ValidationUtilities.isValidUrl("https://composecraft.dev").toString()
    "core_valid_luhn" -> ValidationUtilities.isValidCreditCardLuhn("4242424242424242").toString()
    "core_net_build_url" -> NetworkUtilities.buildUrl("https://api.com", "v1", "users")
    "core_sec_sha256" -> SecurityUtilities.sha256("hello").take(16) + "…"
    "core_json_to_json" -> JsonUtilities.toJson(mapOf("name" to "ComposeCraft"))
    "core_co_backoff" -> CoroutineUtilities.exponentialBackoffDelay(2).toString() + " ms"
    "core_result_get_or_default" -> ApiResult.Success("data").getOrDefault("fallback")
    "core_result_to_resource" -> ApiResult.Success(42).toResourceState().toString()
    "core_result_is_loading" -> ResourceState.Loading.isLoading().toString()
    "core_result_is_success" -> ResourceState.Success("x").isSuccess().toString()
    "core_result_is_error" -> ResourceState.Error("err").isError().toString()
    "core_result_map_resource" -> ResourceState.Success(1).mapResource { it * 2 }.toString()
    "core_result_fold" -> ApiResult.Success("ok").fold(onSuccess = { it }) ?: "null"
    "core_id_uuid" -> IdUtilities.uuid()
    "core_id_short" -> IdUtilities.shortId(8)
    "core_color_to_hex" -> ColorUtilities.toHex(Color(0xFFFF5722))
    "core_compose_lerp_dp" -> ComposeUtilities.lerpDp(0.dp, 24.dp, 0.5f).toString()
    "core_compose_or_false" -> null.orFalse().toString()
    "core_byte_to_hex" -> ByteUtilities.toHex(byteArrayOf(0xFF.toByte(), 0, 128.toByte()))
    "core_geo_distance" -> GeoUtilities.distanceKm(GeoPoint(37.77, -122.42), GeoPoint(34.05, -118.24)).let { "%.0f km".format(it) }
    "core_lorem_sentence" -> LoremUtilities.sentence()
    "core_page_paginate" -> PagingUtilities.paginate((1..25).toList(), 1, 10).toString()
    "core_email_valid" -> EmailUtilities.isValid("user@example.com").toString()
    "core_version_compare" -> VersionUtilities.compare("2.1.0", "2.0.0").toString()
    "core_random_hex_color" -> RandomUtilities.hexColor()
    else -> demoOutputExtended(id)
}

private fun demoOutputExtended(id: String): String = when (id) {
    "core_format_integer" -> FormatUtilities.formatInteger(1_000_000)
    "core_format_pluralize_count" -> FormatUtilities.pluralizeWithCount(3, "item")
    "core_format_ordinal" -> FormatUtilities.ordinal(21)
    "core_format_phone" -> FormatUtilities.formatPhone("5551234567")
    "core_format_percent" -> FormatUtilities.formatPercent(42.5)
    "core_format_list" -> FormatUtilities.formatList(listOf("A", "B", "C"))
    "core_format_mask_phone" -> FormatUtilities.maskPhone("5551234567")
    "core_format_truncate_middle" -> FormatUtilities.truncateMiddle("abcdefghijklmnop", 12)
    "core_format_credit_card" -> FormatUtilities.formatCreditCard("4242424242424242")
    "core_valid_username" -> ValidationUtilities.isValidUsername("alex_dev").toString()
    "core_valid_hex_color" -> ValidationUtilities.isValidHexColor("#FF5722").toString()
    "core_valid_us_postal" -> ValidationUtilities.isValidUsPostalCode("90210").toString()
    "core_valid_min_length" -> ValidationUtilities.minLength("password", 8).toString()
    "core_valid_max_length" -> ValidationUtilities.maxLength("short", 100).toString()
    "core_valid_length_range" -> ValidationUtilities.lengthInRange("hello", 3, 10).toString()
    "core_valid_alphanumeric" -> ValidationUtilities.isAlphanumeric("abc123").toString()
    "core_valid_numeric" -> ValidationUtilities.isNumeric("12345").toString()
    "core_valid_card_brand" -> ValidationUtilities.creditCardBrand("4242424242424242")
    "core_valid_ipv4" -> ValidationUtilities.isValidIpv4("192.168.0.1").toString()
    "core_valid_json_structure" -> ValidationUtilities.isValidJsonStructure("{\"a\":1}").toString()
    "core_valid_has_upper" -> ValidationUtilities.hasUppercase("Abc").toString()
    "core_valid_has_lower" -> ValidationUtilities.hasLowercase("Abc").toString()
    "core_valid_has_digit" -> ValidationUtilities.hasDigit("Abc1").toString()
    "core_valid_has_special" -> ValidationUtilities.hasSpecialChar("Abc!").toString()
    "core_net_append_query" -> NetworkUtilities.appendQuery("https://api.com/search", mapOf("q" to "compose"))
    "core_net_extract_domain" -> NetworkUtilities.extractDomain("https://api.composecraft.dev/v1") ?: "null"
    "core_net_encode" -> NetworkUtilities.encode("hello world")
    "core_net_bearer" -> NetworkUtilities.bearerHeader("token123")
    "core_net_basic_auth" -> NetworkUtilities.basicAuthHeader("user", "pass")
    "core_net_is_success" -> NetworkUtilities.isSuccessCode(200).toString()
    "core_net_is_client_error" -> NetworkUtilities.isClientError(404).toString()
    "core_net_is_server_error" -> NetworkUtilities.isServerError(500).toString()
    "core_net_parse_query" -> NetworkUtilities.parseQueryParams("https://x.com?q=test&page=2").toString()
    "core_net_strip_query" -> NetworkUtilities.stripQuery("https://x.com/path?q=1")
    "core_sec_md5" -> SecurityUtilities.md5("hello")
    "core_sec_mask_api_key" -> SecurityUtilities.maskApiKey("sk_live_abcdefghijklmnop")
    "core_sec_mask_card" -> SecurityUtilities.maskCreditCard("4242424242424242")
    "core_sec_generate_pin" -> SecurityUtilities.generatePin(6)
    "core_sec_constant_time_equals" -> SecurityUtilities.constantTimeEquals("abc", "abc").toString()
    "core_sec_sanitize" -> SecurityUtilities.sanitizeInput("<script>alert</script>")
    "core_sec_is_base64" -> SecurityUtilities.isProbablyBase64("YWJjZA==").toString()
    "core_json_from_json" -> JsonUtilities.fromJson<Map<String, String>>("{\"v\":1}").toString()
    "core_json_from_list" -> JsonUtilities.fromJsonList<String>("[\"a\",\"b\"]").toString()
    "core_json_pretty" -> JsonUtilities.prettyPrint("{\"a\":1}")
    "core_json_is_valid" -> JsonUtilities.isValidJson("{\"ok\":true}").toString()
    "core_json_merge" -> JsonUtilities.mergeJsonObjects(mapOf("a" to 1), mapOf("b" to 2)).toString()
    "core_co_retry" -> "CoroutineUtilities.retry { api.call() }"
    "core_co_with_timeout" -> "CoroutineUtilities.withTimeoutOrNull(5000) { … }"
    "core_co_ticker" -> "CoroutineUtilities.ticker(1000, Unit)"
    "core_flow_debounce" -> "flow.debounceMs(300)"
    "core_flow_throttle" -> "flow.throttleFirstMs(500)"
    "core_flow_map_not_null" -> "flow.mapNotNullValues { … }"
    "core_flow_distinct_key" -> "flow.distinctByKey { it.id }"
    "core_id_numeric" -> IdUtilities.randomNumericId(6)
    "core_id_prefixed" -> IdUtilities.prefixedId("order")
    "core_id_timestamp" -> IdUtilities.timestampId()
    "core_id_hash" -> IdUtilities.hashCodeId("ComposeCraft")
    "core_color_parse_hex" -> ColorUtilities.parseHex("#FF5722")?.toString() ?: "null"
    "core_color_is_dark" -> ColorUtilities.isDark(Color(0xFF212121)).toString()
    "core_color_content" -> ColorUtilities.contentColorFor(Color(0xFF212121)).toString()
    "core_color_with_alpha" -> ColorUtilities.withAlpha(Color.Red, 0.5f).toString()
    "core_color_blend" -> ColorUtilities.blend(Color.Red, Color.Blue, 0.5f).toString()
    "core_compose_remember_previous" -> "ComposeUtilities.rememberPrevious(value)"
    "core_compose_dp_to_px" -> "16.dp.toPx() in @Composable"
    "core_compose_launch_once" -> "ComposeUtilities.LaunchOnce { load() }"
    "core_byte_from_hex" -> ByteUtilities.fromHex("ff00").toList().toString()
    "core_byte_kb" -> ByteUtilities.kbToBytes(512).toString()
    "core_byte_mb" -> ByteUtilities.mbToBytes(2).toString()
    "core_byte_gb" -> ByteUtilities.gbToBytes(1).toString()
    "core_byte_to_mb" -> ByteUtilities.bytesToMb(2_097_152).toString()
    "core_geo_valid_lat" -> GeoUtilities.isValidLatitude(45.0).toString()
    "core_geo_valid_lon" -> GeoUtilities.isValidLongitude(-122.0).toString()
    "core_geo_valid_coord" -> GeoUtilities.isValidCoordinate(45.0, -122.0).toString()
    "core_geo_format" -> GeoUtilities.formatCoordinate(37.7749, -122.4194)
    "core_geo_bearing" -> GeoUtilities.bearingDegrees(GeoPoint(0.0, 0.0), GeoPoint(1.0, 1.0)).let { "%.0f°".format(it) }
    "core_lorem_word" -> LoremUtilities.word()
    "core_lorem_words" -> LoremUtilities.words(5)
    "core_lorem_paragraph" -> LoremUtilities.paragraph(2)
    "core_page_offset" -> PagingUtilities.offset(2, 10).toString()
    "core_page_total" -> PagingUtilities.totalPages(95, 10).toString()
    "core_page_has_next" -> PagingUtilities.hasNextPage(0, 10, 25).toString()
    "core_page_has_prev" -> PagingUtilities.hasPreviousPage(1).toString()
    "core_page_range" -> PagingUtilities.pageRange(5, 10).toString()
    "core_email_domain" -> EmailUtilities.extractDomain("user@example.com") ?: "null"
    "core_email_local" -> EmailUtilities.extractLocalPart("user@example.com") ?: "null"
    "core_email_normalize" -> EmailUtilities.normalize("  User@Example.COM  ")
    "core_email_corporate" -> EmailUtilities.isCorporate("user@acme.com").toString()
    "core_version_newer" -> VersionUtilities.isNewer("2.1.0", "2.0.0").toString()
    "core_version_older" -> VersionUtilities.isOlder("1.0", "2.0").toString()
    "core_version_same" -> VersionUtilities.isSame("1.0.0", "1.0.0").toString()
    "core_version_major" -> VersionUtilities.parseMajor("2.1.0").toString()
    "core_random_boolean" -> RandomUtilities.boolean().toString()
    "core_random_int_range" -> RandomUtilities.intInRange(1, 100).toString()
    "core_random_pick_one" -> RandomUtilities.pickOne(listOf("UI", "API", "DB")) ?: "null"
    "core_random_pick_many" -> RandomUtilities.pickMany(listOf("A", "B", "C", "D"), 2).toString()
    "core_random_alphanumeric" -> RandomUtilities.alphanumeric(8)
    else -> "Run the usage snippet in your project."
}
