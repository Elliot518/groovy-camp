package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 16:41 2025/8/28
 * @modified by: 
 */

import groovy.json.JsonOutput
import java.time.ZonedDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import com.cap4lab.common.GTimeUtils

// Define formatter to match DataWeave's zone format (offset only, no zone ID)
def zoneOffsetFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")

// Get current time in system default time zone (matches DataWeave's now())
def defaultZoneNow = ZonedDateTime.now()

// Get current time in New York time zone (matches now() >> "America/New_York")
def nyZone = ZoneId.of("America/New_York")
def nyNow = ZonedDateTime.now(nyZone)

// Build result map matching DataWeave output structure
def result = [
        now: defaultZoneNow.format(zoneOffsetFormatter),
        nowWithSpecificTimeZone: nyNow.format(zoneOffsetFormatter),
        epochTime: defaultZoneNow.toInstant().toEpochMilli(),
        nanoseconds: defaultZoneNow.nano,
        milliseconds: GTimeUtils.getMilliseconds(defaultZoneNow), // Use utility method
        seconds: defaultZoneNow.second,
        minutes: defaultZoneNow.minute,
        hour: defaultZoneNow.hour,
        day: defaultZoneNow.dayOfMonth,
        month: defaultZoneNow.monthValue,
        year: defaultZoneNow.year,
        quarter: GTimeUtils.calculateQuarter(defaultZoneNow.monthValue), // Use utility method
        dayOfWeek: defaultZoneNow.dayOfWeek.value,
        dayOfYear: defaultZoneNow.dayOfYear,
        offsetSeconds: defaultZoneNow.offset.totalSeconds,
        formattedDate: defaultZoneNow.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
        formattedTime: defaultZoneNow.format(DateTimeFormatter.ofPattern("hh:mm:ss"))
]

// Output the result as pretty-printed JSON
println(JsonOutput.prettyPrint(JsonOutput.toJson(result)))











