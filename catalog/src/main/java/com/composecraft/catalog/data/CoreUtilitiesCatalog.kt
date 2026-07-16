package com.composecraft.catalog.data

/** 120+ core utility catalog entries — v2.1.0 */
object CoreUtilitiesCatalog {
    val category = ComponentCategory(
        id = "core_utilities",
        title = "Core Utilities",
        description = "120+ string, math, date, network, security, and helper functions",
        emoji = "⚙️",
    )

    private fun u(
        id: String,
        name: String,
        desc: String,
        path: String,
        snippet: String,
    ) = CatalogComponent(
        id = id,
        categoryId = "core_utilities",
        name = name,
        description = desc,
        filePath = "composecraft/src/main/java/com/composecraft/$path",
        usageSnippet = snippet,
    )

    private val stringUtils = listOf(
        u("core_string_capitalize", "capitalize", "Capitalize first character.", "core/text/StringUtilities.kt", "StringUtilities.capitalize(\"hello\")"),
        u("core_string_capitalize_words", "capitalizeWords", "Title-case each word.", "core/text/StringUtilities.kt", "StringUtilities.capitalizeWords(\"hello world\")"),
        u("core_string_truncate", "truncate", "Truncate with ellipsis.", "core/text/StringUtilities.kt", "StringUtilities.truncate(text, 20)"),
        u("core_string_slugify", "slugify", "URL-safe slug from text.", "core/text/StringUtilities.kt", "StringUtilities.slugify(\"Hello World!\")"),
        u("core_string_initials", "initials", "Extract name initials.", "core/text/StringUtilities.kt", "StringUtilities.initials(\"Alex Morgan\")"),
        u("core_string_remove_whitespace", "removeExtraWhitespace", "Collapse extra spaces.", "core/text/StringUtilities.kt", "StringUtilities.removeExtraWhitespace(text)"),
        u("core_string_word_count", "wordCount", "Count words in text.", "core/text/StringUtilities.kt", "StringUtilities.wordCount(text)"),
        u("core_string_reverse", "reverse", "Reverse a string.", "core/text/StringUtilities.kt", "StringUtilities.reverse(text)"),
        u("core_string_contains_ignore_case", "containsIgnoreCase", "Case-insensitive contains.", "core/text/StringUtilities.kt", "StringUtilities.containsIgnoreCase(text, query)"),
        u("core_string_pad_center", "padCenter", "Center-pad to length.", "core/text/StringUtilities.kt", "StringUtilities.padCenter(text, 20)"),
        u("core_string_is_blank", "isBlankOrEmpty", "Null-safe blank check.", "core/text/StringUtilities.kt", "StringUtilities.isBlankOrEmpty(text)"),
        u("core_string_or_default", "orDefault", "Fallback for blank strings.", "core/text/StringUtilities.kt", "StringUtilities.orDefault(text, \"N/A\")"),
        u("core_string_repeat_safe", "repeatSafe", "Repeat without negative count.", "core/text/StringUtilities.kt", "StringUtilities.repeatSafe(\"-\", 5)"),
        u("core_string_remove_prefix_ic", "removePrefixIgnoreCase", "Strip prefix case-insensitively.", "core/text/StringUtilities.kt", "StringUtilities.removePrefixIgnoreCase(text, \"pre\")"),
        u("core_string_camel_to_snake", "camelToSnake", "Convert camelCase to snake_case.", "core/text/StringUtilities.kt", "StringUtilities.camelToSnake(\"myVarName\")"),
    )

    private val numberUtils = listOf(
        u("core_number_clamp_int", "clamp (Int)", "Coerce int into range.", "core/math/NumberUtilities.kt", "NumberUtilities.clamp(value, 0, 100)"),
        u("core_number_clamp_float", "clamp (Float)", "Coerce float into range.", "core/math/NumberUtilities.kt", "NumberUtilities.clamp(1.5f, 0f, 1f)"),
        u("core_number_lerp", "lerp", "Linear interpolation.", "core/math/NumberUtilities.kt", "NumberUtilities.lerp(0f, 100f, 0.5f)"),
        u("core_number_round_to", "roundTo", "Round to N decimals.", "core/math/NumberUtilities.kt", "NumberUtilities.roundTo(3.14159, 2)"),
        u("core_number_format_compact", "formatCompact", "Compact K/M/B format.", "core/math/NumberUtilities.kt", "NumberUtilities.formatCompact(1_500_000)"),
        u("core_number_is_between", "isBetween", "Check inclusive range.", "core/math/NumberUtilities.kt", "NumberUtilities.isBetween(n, 1, 10)"),
        u("core_number_percent_of", "percentOf", "Part as percent of total.", "core/math/NumberUtilities.kt", "NumberUtilities.percentOf(25.0, 100.0)"),
        u("core_number_to_percentage", "toPercentage", "Format as percent string.", "core/math/NumberUtilities.kt", "NumberUtilities.toPercentage(42.5)"),
        u("core_number_average", "average", "Mean of doubles.", "core/math/NumberUtilities.kt", "NumberUtilities.average(listOf(1.0, 2.0, 3.0))"),
        u("core_number_median", "median", "Median of integers.", "core/math/NumberUtilities.kt", "NumberUtilities.median(listOf(1, 3, 5))"),
        u("core_number_map_range", "mapRange", "Remap value between ranges.", "core/math/NumberUtilities.kt", "NumberUtilities.mapRange(50f, 0f, 100f, 0f, 1f)"),
        u("core_number_is_even", "isEven", "Check even integer.", "core/math/NumberUtilities.kt", "NumberUtilities.isEven(4)"),
        u("core_number_is_odd", "isOdd", "Check odd integer.", "core/math/NumberUtilities.kt", "NumberUtilities.isOdd(7)"),
    )

    private val collectionUtils = listOf(
        u("core_list_safe_get", "safeGet", "Null-safe list index.", "core/collection/CollectionUtilities.kt", "list.safeGet(3)"),
        u("core_list_swap", "swap", "Swap two list indices.", "core/collection/CollectionUtilities.kt", "list.swap(0, 2)"),
        u("core_list_null_if_empty", "nullIfEmpty", "Empty list to null.", "core/collection/CollectionUtilities.kt", "list.nullIfEmpty()"),
        u("core_list_rotate", "rotate", "Rotate list by steps.", "core/collection/CollectionUtilities.kt", "list.rotate(1)"),
        u("core_list_find_duplicates", "findDuplicates", "Find duplicate elements.", "core/collection/CollectionUtilities.kt", "list.findDuplicates()"),
        u("core_list_distinct_by_last", "distinctByLast", "Distinct keeping last occurrence.", "core/collection/CollectionUtilities.kt", "list.distinctByLast { it.id }"),
        u("core_list_chunk_safe", "chunkSafe", "Safe list chunking.", "core/collection/CollectionUtilities.kt", "list.chunkSafe(10)"),
        u("core_list_partition_by", "partitionBy", "Split list by predicate.", "core/collection/CollectionUtilities.kt", "list.partitionBy { it.active }"),
        u("core_map_merge_with", "mergeWith", "Merge two maps.", "core/collection/CollectionUtilities.kt", "map.mergeWith(other)"),
        u("core_list_group_sorted", "groupSortedBy", "Group and sort keys.", "core/collection/CollectionUtilities.kt", "list.groupSortedBy { it.category }"),
        u("core_list_second_or_null", "secondOrNull", "Second element or null.", "core/collection/CollectionUtilities.kt", "list.secondOrNull()"),
        u("core_list_replace_at", "replaceAt", "Immutable replace at index.", "core/collection/CollectionUtilities.kt", "list.replaceAt(1, item)"),
        u("core_list_remove_at_safe", "removeAtSafe", "Remove index safely.", "core/collection/CollectionUtilities.kt", "list.removeAtSafe(2)"),
    )

    private val dateTimeUtils = listOf(
        u("core_date_is_today", "isToday", "Check if timestamp is today.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.isToday(epochMillis)"),
        u("core_date_is_yesterday", "isYesterday", "Check if timestamp is yesterday.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.isYesterday(epochMillis)"),
        u("core_date_is_same_day", "isSameDay", "Same calendar day check.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.isSameDay(a, b)"),
        u("core_date_start_of_day", "startOfDay", "Midnight timestamp.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.startOfDay(epochMillis)"),
        u("core_date_end_of_day", "endOfDay", "End-of-day timestamp.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.endOfDay(epochMillis)"),
        u("core_date_days_between", "daysBetween", "Days between timestamps.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.daysBetween(start, end)"),
        u("core_date_add_days", "addDays", "Add days to timestamp.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.addDays(now, 7)"),
        u("core_date_add_hours", "addHours", "Add hours to timestamp.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.addHours(now, 2)"),
        u("core_date_format_iso", "formatIso", "ISO-8601 format.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.formatIso(epochMillis)"),
        u("core_date_parse_iso", "parseIsoOrNull", "Parse ISO or null.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.parseIsoOrNull(iso)"),
        u("core_date_age", "ageFromBirthday", "Age from birthday millis.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.ageFromBirthday(birthdayMillis)"),
        u("core_date_format_duration", "formatDurationMillis", "HH:MM:SS duration.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.formatDurationMillis(125_000)"),
        u("core_date_is_future", "isFuture", "Timestamp in future.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.isFuture(epochMillis)"),
        u("core_date_is_past", "isPast", "Timestamp in past.", "core/time/DateTimeUtilities.kt", "DateTimeUtilities.isPast(epochMillis)"),
    )

    private val formatUtils = listOf(
        u("core_format_decimal", "formatDecimal", "Locale decimal format.", "core/format/FormatUtilities.kt", "FormatUtilities.formatDecimal(3.14159, 2)"),
        u("core_format_integer", "formatInteger", "Locale integer format.", "core/format/FormatUtilities.kt", "FormatUtilities.formatInteger(1_000_000)"),
        u("core_format_pluralize", "pluralize", "Singular/plural pick.", "core/format/FormatUtilities.kt", "FormatUtilities.pluralize(3, \"item\")"),
        u("core_format_pluralize_count", "pluralizeWithCount", "Count + plural label.", "core/format/FormatUtilities.kt", "FormatUtilities.pluralizeWithCount(3, \"item\")"),
        u("core_format_ordinal", "ordinal", "1st, 2nd, 3rd…", "core/format/FormatUtilities.kt", "FormatUtilities.ordinal(21)"),
        u("core_format_phone", "formatPhone", "US phone format.", "core/format/FormatUtilities.kt", "FormatUtilities.formatPhone(\"5551234567\")"),
        u("core_format_file_size", "formatFileSize", "Human-readable bytes.", "core/format/FormatUtilities.kt", "FormatUtilities.formatFileSize(1_048_576)"),
        u("core_format_percent", "formatPercent", "Percent string.", "core/format/FormatUtilities.kt", "FormatUtilities.formatPercent(42.5)"),
        u("core_format_list", "formatList", "Oxford-style list.", "core/format/FormatUtilities.kt", "FormatUtilities.formatList(listOf(\"A\", \"B\", \"C\"))"),
        u("core_format_mask_email", "maskEmail", "Mask email for display.", "core/format/FormatUtilities.kt", "FormatUtilities.maskEmail(\"user@mail.com\")"),
        u("core_format_mask_phone", "maskPhone", "Mask phone digits.", "core/format/FormatUtilities.kt", "FormatUtilities.maskPhone(\"5551234567\")"),
        u("core_format_truncate_middle", "truncateMiddle", "Middle ellipsis truncate.", "core/format/FormatUtilities.kt", "FormatUtilities.truncateMiddle(hash, 12)"),
        u("core_format_credit_card", "formatCreditCard", "Spaced card groups.", "core/format/FormatUtilities.kt", "FormatUtilities.formatCreditCard(\"4242424242424242\")"),
    )

    private val validationUtils = listOf(
        u("core_valid_url", "isValidUrl", "HTTP(S) URL check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidUrl(url)"),
        u("core_valid_username", "isValidUsername", "Alphanumeric username.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidUsername(name)"),
        u("core_valid_hex_color", "isValidHexColor", "Hex color validation.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidHexColor(\"#FF5722\")"),
        u("core_valid_us_postal", "isValidUsPostalCode", "US ZIP validation.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidUsPostalCode(\"90210\")"),
        u("core_valid_min_length", "minLength", "Minimum length check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.minLength(text, 8)"),
        u("core_valid_max_length", "maxLength", "Maximum length check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.maxLength(text, 100)"),
        u("core_valid_length_range", "lengthInRange", "Length range check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.lengthInRange(text, 3, 20)"),
        u("core_valid_alphanumeric", "isAlphanumeric", "Letters and digits only.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isAlphanumeric(text)"),
        u("core_valid_numeric", "isNumeric", "Digits only.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isNumeric(text)"),
        u("core_valid_luhn", "isValidCreditCardLuhn", "Luhn card check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidCreditCardLuhn(number)"),
        u("core_valid_card_brand", "creditCardBrand", "Detect card brand.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.creditCardBrand(number)"),
        u("core_valid_ipv4", "isValidIpv4", "IPv4 address check.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidIpv4(\"192.168.0.1\")"),
        u("core_valid_json_structure", "isValidJsonStructure", "Looks like JSON.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.isValidJsonStructure(text)"),
        u("core_valid_has_upper", "hasUppercase", "Contains uppercase.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.hasUppercase(text)"),
        u("core_valid_has_lower", "hasLowercase", "Contains lowercase.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.hasLowercase(text)"),
        u("core_valid_has_digit", "hasDigit", "Contains digit.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.hasDigit(text)"),
        u("core_valid_has_special", "hasSpecialChar", "Contains special char.", "core/validation/ValidationUtilities.kt", "ValidationUtilities.hasSpecialChar(text)"),
    )

    private val networkUtils = listOf(
        u("core_net_build_url", "buildUrl", "Join base and path segments.", "core/network/NetworkUtilities.kt", "NetworkUtilities.buildUrl(\"https://api.com\", \"v1\", \"users\")"),
        u("core_net_append_query", "appendQuery", "Append query params.", "core/network/NetworkUtilities.kt", "NetworkUtilities.appendQuery(url, mapOf(\"q\" to \"test\"))"),
        u("core_net_extract_domain", "extractDomain", "Domain from URL.", "core/network/NetworkUtilities.kt", "NetworkUtilities.extractDomain(url)"),
        u("core_net_encode", "encode", "URL-encode value.", "core/network/NetworkUtilities.kt", "NetworkUtilities.encode(\"hello world\")"),
        u("core_net_bearer", "bearerHeader", "Bearer auth header.", "core/network/NetworkUtilities.kt", "NetworkUtilities.bearerHeader(token)"),
        u("core_net_basic_auth", "basicAuthHeader", "Basic auth header.", "core/network/NetworkUtilities.kt", "NetworkUtilities.basicAuthHeader(user, pass)"),
        u("core_net_is_success", "isSuccessCode", "2xx status check.", "core/network/NetworkUtilities.kt", "NetworkUtilities.isSuccessCode(200)"),
        u("core_net_is_client_error", "isClientError", "4xx status check.", "core/network/NetworkUtilities.kt", "NetworkUtilities.isClientError(404)"),
        u("core_net_is_server_error", "isServerError", "5xx status check.", "core/network/NetworkUtilities.kt", "NetworkUtilities.isServerError(500)"),
        u("core_net_parse_query", "parseQueryParams", "Parse URL query map.", "core/network/NetworkUtilities.kt", "NetworkUtilities.parseQueryParams(url)"),
        u("core_net_strip_query", "stripQuery", "Remove query string.", "core/network/NetworkUtilities.kt", "NetworkUtilities.stripQuery(url)"),
    )

    private val securityUtils = listOf(
        u("core_sec_md5", "md5", "MD5 hash hex.", "core/security/SecurityUtilities.kt", "SecurityUtilities.md5(input)"),
        u("core_sec_sha256", "sha256", "SHA-256 hash hex.", "core/security/SecurityUtilities.kt", "SecurityUtilities.sha256(input)"),
        u("core_sec_mask_api_key", "maskApiKey", "Mask API key for logs.", "core/security/SecurityUtilities.kt", "SecurityUtilities.maskApiKey(key)"),
        u("core_sec_mask_card", "maskCreditCard", "Mask card number.", "core/security/SecurityUtilities.kt", "SecurityUtilities.maskCreditCard(number)"),
        u("core_sec_generate_pin", "generatePin", "Random numeric PIN.", "core/security/SecurityUtilities.kt", "SecurityUtilities.generatePin(6)"),
        u("core_sec_constant_time_equals", "constantTimeEquals", "Timing-safe string compare.", "core/security/SecurityUtilities.kt", "SecurityUtilities.constantTimeEquals(a, b)"),
        u("core_sec_sanitize", "sanitizeInput", "Strip XSS-like chars.", "core/security/SecurityUtilities.kt", "SecurityUtilities.sanitizeInput(input)"),
        u("core_sec_is_base64", "isProbablyBase64", "Base64 shape check.", "core/security/SecurityUtilities.kt", "SecurityUtilities.isProbablyBase64(value)"),
    )

    private val jsonUtils = listOf(
        u("core_json_to_json", "toJson", "Serialize to JSON.", "core/json/JsonUtilities.kt", "JsonUtilities.toJson(myObject)"),
        u("core_json_from_json", "fromJson", "Deserialize from JSON.", "core/json/JsonUtilities.kt", "JsonUtilities.fromJson<MyType>(json)"),
        u("core_json_from_list", "fromJsonList", "Parse JSON array.", "core/json/JsonUtilities.kt", "JsonUtilities.fromJsonList<Item>(json)"),
        u("core_json_pretty", "prettyPrint", "Pretty-print JSON.", "core/json/JsonUtilities.kt", "JsonUtilities.prettyPrint(json)"),
        u("core_json_is_valid", "isValidJson", "Valid JSON check.", "core/json/JsonUtilities.kt", "JsonUtilities.isValidJson(json)"),
        u("core_json_merge", "mergeJsonObjects", "Merge JSON object maps.", "core/json/JsonUtilities.kt", "JsonUtilities.mergeJsonObjects(base, overlay)"),
    )

    private val coroutineUtils = listOf(
        u("core_co_retry", "retry", "Retry with backoff.", "core/coroutines/CoroutineUtilities.kt", "CoroutineUtilities.retry(times = 3) { api.call() }"),
        u("core_co_with_timeout", "withTimeoutOrNull", "Timeout wrapper.", "core/coroutines/CoroutineUtilities.kt", "CoroutineUtilities.withTimeoutOrNull(5000) { fetch() }"),
        u("core_co_ticker", "ticker", "Periodic flow emitter.", "core/coroutines/CoroutineUtilities.kt", "CoroutineUtilities.ticker(1000, Unit)"),
        u("core_co_backoff", "exponentialBackoffDelay", "Exponential backoff ms.", "core/coroutines/CoroutineUtilities.kt", "CoroutineUtilities.exponentialBackoffDelay(attempt = 2)"),
    )

    private val flowUtils = listOf(
        u("core_flow_debounce", "debounceMs", "Debounce flow emissions.", "core/coroutines/FlowUtilities.kt", "flow.debounceMs(300)"),
        u("core_flow_throttle", "throttleFirstMs", "Conflate/throttle flow.", "core/coroutines/FlowUtilities.kt", "flow.throttleFirstMs(500)"),
        u("core_flow_map_not_null", "mapNotNullValues", "Map and filter nulls.", "core/coroutines/FlowUtilities.kt", "flow.mapNotNullValues { it?.name }"),
        u("core_flow_distinct_key", "distinctByKey", "Distinct by key selector.", "core/coroutines/FlowUtilities.kt", "flow.distinctByKey { it.id }"),
    )

    private val resultUtils = listOf(
        u("core_result_get_or_default", "getOrDefault", "Default on null result.", "core/result/ResultExtensions.kt", "result.getOrDefault(fallback)"),
        u("core_result_to_resource", "toResourceState", "ApiResult → ResourceState.", "core/result/ResultExtensions.kt", "result.toResourceState()"),
        u("core_result_is_loading", "isLoading", "ResourceState loading check.", "core/result/ResultExtensions.kt", "state.isLoading()"),
        u("core_result_is_success", "isSuccess", "ResourceState success check.", "core/result/ResultExtensions.kt", "state.isSuccess()"),
        u("core_result_is_error", "isError", "ResourceState error check.", "core/result/ResultExtensions.kt", "state.isError()"),
        u("core_result_map_resource", "mapResource", "Map ResourceState data.", "core/result/ResultExtensions.kt", "state.mapResource { it.name }"),
        u("core_result_fold", "fold", "Fold ApiResult branches.", "core/result/ResultExtensions.kt", "result.fold(onSuccess = { it })"),
    )

    private val idUtils = listOf(
        u("core_id_uuid", "uuid", "Random UUID string.", "core/id/IdUtilities.kt", "IdUtilities.uuid()"),
        u("core_id_short", "shortId", "Short random id.", "core/id/IdUtilities.kt", "IdUtilities.shortId(8)"),
        u("core_id_numeric", "randomNumericId", "Numeric random id.", "core/id/IdUtilities.kt", "IdUtilities.randomNumericId(6)"),
        u("core_id_prefixed", "prefixedId", "Prefix + short id.", "core/id/IdUtilities.kt", "IdUtilities.prefixedId(\"order\")"),
        u("core_id_timestamp", "timestampId", "Timestamp-based id.", "core/id/IdUtilities.kt", "IdUtilities.timestampId()"),
        u("core_id_hash", "hashCodeId", "Hash-based hex id.", "core/id/IdUtilities.kt", "IdUtilities.hashCodeId(input)"),
    )

    private val colorUtils = listOf(
        u("core_color_parse_hex", "parseHex", "Parse #RRGGBB color.", "core/color/ColorUtilities.kt", "ColorUtilities.parseHex(\"#FF5722\")"),
        u("core_color_to_hex", "toHex", "Color to hex string.", "core/color/ColorUtilities.kt", "ColorUtilities.toHex(color)"),
        u("core_color_is_dark", "isDark", "Luminance dark check.", "core/color/ColorUtilities.kt", "ColorUtilities.isDark(color)"),
        u("core_color_content", "contentColorFor", "On-color for background.", "core/color/ColorUtilities.kt", "ColorUtilities.contentColorFor(bg)"),
        u("core_color_with_alpha", "withAlpha", "Set color alpha.", "core/color/ColorUtilities.kt", "ColorUtilities.withAlpha(color, 0.5f)"),
        u("core_color_blend", "blend", "Blend two colors.", "core/color/ColorUtilities.kt", "ColorUtilities.blend(c1, c2, 0.5f)"),
    )

    private val composeUtils = listOf(
        u("core_compose_remember_previous", "rememberPrevious", "Previous Compose value.", "core/compose/ComposeUtilities.kt", "ComposeUtilities.rememberPrevious(flag)"),
        u("core_compose_dp_to_px", "Dp.toPx", "Dp to pixels.", "core/compose/ComposeUtilities.kt", "16.dp.toPx()"),
        u("core_compose_lerp_dp", "lerpDp", "Interpolate Dp values.", "core/compose/ComposeUtilities.kt", "ComposeUtilities.lerpDp(0.dp, 24.dp, 0.5f)"),
        u("core_compose_or_false", "orFalse", "Nullable Boolean default.", "core/compose/ComposeUtilities.kt", "nullableFlag.orFalse()"),
        u("core_compose_launch_once", "LaunchOnce", "One-shot LaunchedEffect.", "core/compose/ComposeUtilities.kt", "ComposeUtilities.LaunchOnce { load() }"),
    )

    private val byteUtils = listOf(
        u("core_byte_to_hex", "toHex", "ByteArray to hex.", "core/byte/ByteUtilities.kt", "ByteUtilities.toHex(bytes)"),
        u("core_byte_from_hex", "fromHex", "Hex to ByteArray.", "core/byte/ByteUtilities.kt", "ByteUtilities.fromHex(\"ff00\")"),
        u("core_byte_kb", "kbToBytes", "KB to bytes.", "core/byte/ByteUtilities.kt", "ByteUtilities.kbToBytes(512)"),
        u("core_byte_mb", "mbToBytes", "MB to bytes.", "core/byte/ByteUtilities.kt", "ByteUtilities.mbToBytes(2)"),
        u("core_byte_gb", "gbToBytes", "GB to bytes.", "core/byte/ByteUtilities.kt", "ByteUtilities.gbToBytes(1)"),
        u("core_byte_to_mb", "bytesToMb", "Bytes to MB.", "core/byte/ByteUtilities.kt", "ByteUtilities.bytesToMb(bytes)"),
    )

    private val geoUtils = listOf(
        u("core_geo_distance", "distanceKm", "Haversine distance km.", "core/geo/GeoUtilities.kt", "GeoUtilities.distanceKm(from, to)"),
        u("core_geo_valid_lat", "isValidLatitude", "Latitude range check.", "core/geo/GeoUtilities.kt", "GeoUtilities.isValidLatitude(45.0)"),
        u("core_geo_valid_lon", "isValidLongitude", "Longitude range check.", "core/geo/GeoUtilities.kt", "GeoUtilities.isValidLongitude(-122.0)"),
        u("core_geo_valid_coord", "isValidCoordinate", "Lat/lon pair check.", "core/geo/GeoUtilities.kt", "GeoUtilities.isValidCoordinate(lat, lon)"),
        u("core_geo_format", "formatCoordinate", "Format lat, lon.", "core/geo/GeoUtilities.kt", "GeoUtilities.formatCoordinate(lat, lon)"),
        u("core_geo_bearing", "bearingDegrees", "Bearing between points.", "core/geo/GeoUtilities.kt", "GeoUtilities.bearingDegrees(from, to)"),
    )

    private val loremUtils = listOf(
        u("core_lorem_word", "word", "Random lorem word.", "core/lorem/LoremUtilities.kt", "LoremUtilities.word()"),
        u("core_lorem_words", "words", "N lorem words.", "core/lorem/LoremUtilities.kt", "LoremUtilities.words(10)"),
        u("core_lorem_sentence", "sentence", "Random lorem sentence.", "core/lorem/LoremUtilities.kt", "LoremUtilities.sentence()"),
        u("core_lorem_paragraph", "paragraph", "Multi-sentence paragraph.", "core/lorem/LoremUtilities.kt", "LoremUtilities.paragraph(3)"),
    )

    private val pagingUtils = listOf(
        u("core_page_offset", "offset", "Page offset index.", "core/paging/PagingUtilities.kt", "PagingUtilities.offset(page, pageSize)"),
        u("core_page_total", "totalPages", "Total page count.", "core/paging/PagingUtilities.kt", "PagingUtilities.totalPages(100, 10)"),
        u("core_page_has_next", "hasNextPage", "More pages available.", "core/paging/PagingUtilities.kt", "PagingUtilities.hasNextPage(page, size, total)"),
        u("core_page_has_prev", "hasPreviousPage", "Previous page exists.", "core/paging/PagingUtilities.kt", "PagingUtilities.hasPreviousPage(page)"),
        u("core_page_range", "pageRange", "Visible page window.", "core/paging/PagingUtilities.kt", "PagingUtilities.pageRange(current, total)"),
        u("core_page_paginate", "paginate", "Slice list for page.", "core/paging/PagingUtilities.kt", "PagingUtilities.paginate(items, page, size)"),
    )

    private val emailUtils = listOf(
        u("core_email_valid", "isValid", "Email format check.", "core/email/EmailUtilities.kt", "EmailUtilities.isValid(email)"),
        u("core_email_domain", "extractDomain", "Email domain part.", "core/email/EmailUtilities.kt", "EmailUtilities.extractDomain(email)"),
        u("core_email_local", "extractLocalPart", "Email local part.", "core/email/EmailUtilities.kt", "EmailUtilities.extractLocalPart(email)"),
        u("core_email_normalize", "normalize", "Lowercase trim email.", "core/email/EmailUtilities.kt", "EmailUtilities.normalize(email)"),
        u("core_email_corporate", "isCorporate", "Non-free email domain.", "core/email/EmailUtilities.kt", "EmailUtilities.isCorporate(email)"),
    )

    private val versionUtils = listOf(
        u("core_version_compare", "compare", "Semver-style compare.", "core/version/VersionUtilities.kt", "VersionUtilities.compare(\"2.1.0\", \"2.0.0\")"),
        u("core_version_newer", "isNewer", "Current > other.", "core/version/VersionUtilities.kt", "VersionUtilities.isNewer(\"2.1.0\", \"2.0.0\")"),
        u("core_version_older", "isOlder", "Current < other.", "core/version/VersionUtilities.kt", "VersionUtilities.isOlder(\"1.0\", \"2.0\")"),
        u("core_version_same", "isSame", "Versions equal.", "core/version/VersionUtilities.kt", "VersionUtilities.isSame(\"1.0.0\", \"1.0.0\")"),
        u("core_version_major", "parseMajor", "Parse major segment.", "core/version/VersionUtilities.kt", "VersionUtilities.parseMajor(\"2.1.0\")"),
    )

    private val randomUtils = listOf(
        u("core_random_boolean", "boolean", "Random true/false.", "core/random/RandomUtilities.kt", "RandomUtilities.boolean(0.3f)"),
        u("core_random_int_range", "intInRange", "Random int in range.", "core/random/RandomUtilities.kt", "RandomUtilities.intInRange(1, 100)"),
        u("core_random_pick_one", "pickOne", "Random list item.", "core/random/RandomUtilities.kt", "RandomUtilities.pickOne(tags)"),
        u("core_random_pick_many", "pickMany", "Random N items.", "core/random/RandomUtilities.kt", "RandomUtilities.pickMany(tags, 3)"),
        u("core_random_hex_color", "hexColor", "Random hex color.", "core/random/RandomUtilities.kt", "RandomUtilities.hexColor()"),
        u("core_random_alphanumeric", "alphanumeric", "Random alphanumeric.", "core/random/RandomUtilities.kt", "RandomUtilities.alphanumeric(12)"),
    )

    val components: List<CatalogComponent> =
        stringUtils + numberUtils + collectionUtils + dateTimeUtils + formatUtils +
            validationUtils + networkUtils + securityUtils + jsonUtils + coroutineUtils +
            flowUtils + resultUtils + idUtils + colorUtils + composeUtils + byteUtils +
            geoUtils + loremUtils + pagingUtils + emailUtils + versionUtils + randomUtils
}
