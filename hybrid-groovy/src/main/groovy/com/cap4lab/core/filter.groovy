package com.cap4lab.core

import com.cap4lab.common.JsonFileReader
import groovy.json.JsonOutput

/**
 * @author: Elliot
 * @description: filter
 * @date: Created in 17:14 2025/8/21
 * @modified by: 
 */

try {
    // Read JSON file using the common utility class
    def payload = JsonFileReader.readJsonFromClasspath("core/persons.json")

    def filteredResult = payload.findAll { item ->
        // Safe navigation operator (?. ) to prevent NPE
        def age = item?.details?.age
        // Only include if age exists and meets condition
        age != null && age >= 28
    }

    // Output as pretty-printed JSON
    println JsonOutput.prettyPrint(JsonOutput.toJson(filteredResult))
} catch (Exception e) {
    println("Processing failed: ${e.message}")
    e.printStackTrace()
}
