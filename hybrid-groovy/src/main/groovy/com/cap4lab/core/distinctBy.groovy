package com.cap4lab.core

/**
 * @author: Elliot
 * @description: distinctBy
 * @date: Created in 15:20 2025/8/21
 * @modified by: 
 */

import groovy.json.JsonOutput
import com.cap4lab.common.JsonFileReader

try {
    // Read JSON file using the common utility class
    def payload = JsonFileReader.readJsonFromClasspath("core/basic/distinct.json")

    // Deduplicate authors using Java-compatible logic (works for any List type)
    def uniqueAuthors = new ArrayList<>(new LinkedHashSet<>(payload.author))

    // Execute data transformation logic
    def transformed = [
            book: [
                    title: payload.title,
                    year: payload.year,
                    authors: uniqueAuthors // Use deduplicated list
            ]
    ]

    // Output formatted JSON result
    println(JsonOutput.prettyPrint(JsonOutput.toJson(transformed)))
} catch (Exception e) {
    println("Processing failed: ${e.message}")
    e.printStackTrace()
}
