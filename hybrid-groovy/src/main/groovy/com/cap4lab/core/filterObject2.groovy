package com.cap4lab.core

import com.cap4lab.common.JsonFileReader
import groovy.json.JsonOutput

/**
 * @author: Elliot
 * @description: filterObject
 * @date: Created in 18:28 2025/8/21
 * @modified by: 
 */

try {
    // Read JSON file using the common utility class
    def payload = JsonFileReader.readJsonFromClasspath("core/basic/filterObject2.json")

    // Equivalent to DataWeave's filterObject ((value, key) -> key startsWith "letter")
    def filtered = payload.findAll { entry ->
        entry.key.startsWith("letter")
    }

    // Output the filtered result as pretty-printed JSON
    println(JsonOutput.prettyPrint(JsonOutput.toJson(filtered)))
} catch (Exception e) {
    println("Processing failed: ${e.message}")
    e.printStackTrace()
}