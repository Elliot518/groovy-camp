package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 16:12 2025/8/27
 * @modified by: 
 */

import groovy.json.JsonOutput

// Define variables matching DataWeave example
def someString = "something"
def nullString = null

// Returns true for: null, empty string, or string with only whitespace
static boolean isBlank(String str) {
    // Handle null case first, then check if trimmed string is empty
    return str == null || str.trim().isEmpty()
}

// Build result map matching DataWeave output structure
def result = [
        // Checking if the string is blank
        "emptyString": isBlank(""),
        "stringWithSpaces": isBlank("      "),
        "textString": isBlank(someString),
        "nullString": isBlank(nullString),
        // Checking if the string is not blank
        "notEmptyTextString": !isBlank(" 1234"),
        "notEmptyTextStringTwo": !isBlank("")
]

// Output the result as pretty-printed JSON
println(JsonOutput.prettyPrint(JsonOutput.toJson(result)))
