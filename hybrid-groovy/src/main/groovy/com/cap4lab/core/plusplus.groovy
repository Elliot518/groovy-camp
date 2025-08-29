package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 16:23 2025/8/20
 * @modified by: 
 */

import groovy.json.JsonOutput

// Concatenate the lists using the + operator (equivalent to DataWeave's ++)
def combinedResult = [0, 1, 2] + ["a", "b", "c"]

// Create the final structure matching DataWeave's output format
def output = [
        result: combinedResult
]

// Convert to pretty-printed JSON (matches DataWeave's output application/json)
String jsonOutput = JsonOutput.prettyPrint(JsonOutput.toJson(output))

// Print the result
println(jsonOutput)

