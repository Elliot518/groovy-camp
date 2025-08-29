package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 17:19 2025/8/20
 * @modified by: 
 */

import groovy.json.JsonOutput

// Perform list subtraction (equivalent to DataWeave's -- operator)
// This removes all occurrences of elements in elementsToRemove from originalList
def resultList = [0, 1, 1, 2] - [1, 2]

// Create the final structure matching the DataWeave output format
def output = [
        a: resultList
]

// Convert to pretty-printed JSON
String jsonOutput = JsonOutput.prettyPrint(JsonOutput.toJson(output))

// Print the result
println(jsonOutput)
