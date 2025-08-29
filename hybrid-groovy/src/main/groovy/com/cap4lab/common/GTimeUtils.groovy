package com.cap4lab.common

import java.time.ZonedDateTime

/**
 * @author: Elliot
 * @description: Groovy time utility class providing DataWeave-like time operations
 * @date: Created in 16:54 2025/8/28
 * @modified by: 
 */

class GTimeUtils {

    /**
     * Calculates quarter (1-4) from month number (1-12)
     * Mimics DataWeave's now().quarter behavior
     *
     * @param month Month number (1-12)
     * @return Quarter number (1-4)
     */
    static int calculateQuarter(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12")
        }
        return (month + 2) / 3 as Integer
    }

    /**
     * Extracts millisecond component (0-999) from a ZonedDateTime
     * Mimics DataWeave's now().milliseconds behavior
     *
     * @param zonedDateTime The date-time object to extract milliseconds from
     * @return Millisecond component (0-999)
     */
    static int getMilliseconds(ZonedDateTime zonedDateTime) {
        if (!zonedDateTime) {
            throw new IllegalArgumentException("ZonedDateTime cannot be null")
        }
        return zonedDateTime.toInstant().toEpochMilli() % 1000 as Integer
    }
}
