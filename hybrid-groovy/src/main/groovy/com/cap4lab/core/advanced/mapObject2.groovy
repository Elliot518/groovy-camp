package com.cap4lab.core.advanced

/**
 * @author: Elliot
 * @description:
 * @date: Created in 15:18 2025/7/11
 * @modified by: 
 */

import groovy.json.JsonOutput
import groovy.json.JsonSlurper

// Read XML resource file
def classLoader = getClass().classLoader
def inputStream = classLoader.getResourceAsStream("core/sheet.json")
if (!inputStream) {
    throw new RuntimeException("No resource file: core/sheet.json")
}

// Parse JSON data
def jsonSlurper = new JsonSlurper()
def payload = jsonSlurper.parse(inputStream)

// Define the data to append (corresponding to var append in DataWeave)
def append = [
        "Id": "2",
        "Access": "4444",
        "Subteam": "1"
]

// The function to extract numbers (corresponding to DataWeave's extractNumber)
def extractNumber(String pageName) {
    def matcher = pageName =~ /\(sheet\)([0-9]+)/  //  Match the "(sheet) number" format
    return matcher.matches() ? matcher[0][1] : null  // Return the captured numeric part
}

// Process each key-value pair (corresponding to DataWeave's mapObject)
def result = [:]
payload.each { key, value ->
    def extractedId = extractNumber(key)
    if (extractedId == append.Id) {
        // Key correction: Perform the "append element" operation on the array (corresponding to DataWeave's value << append)
        if (value instanceof List) {
            value = value + [append]  // Original array + new element (append)
        } else {
            // If the original value is not an array, convert it to an array and append it (to accommodate edge cases)
            value = [value, append]
        }
    }
    result[key] = value  // Keep the original key-value pairs (do not modify when not matched)
}

// Output result (consistent with MuleSoft output)
println JsonOutput.prettyPrint(JsonOutput.toJson(result))





