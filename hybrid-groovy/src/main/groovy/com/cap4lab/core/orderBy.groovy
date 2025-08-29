package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 17:37 2025/8/28
 * @modified by: 
 */

import groovy.json.JsonOutput

// 1. Define the original entries as a list (to preserve duplicates)
def entries = [
        [key: "letter", value: "b"],
        [key: "letter", value: "c"],
        [key: "letter", value: "a"]
]

// 2. Sort entries by value (equivalent to DataWeave's orderBy ((value, key) -> value))
def sortedEntries = entries.sort { it.value } // Sorts to ["a", "b", "c"]

// 3. Manually build JSON string to preserve duplicate keys
// (because standard JSON serializers remove duplicates)
def jsonBuilder = new StringBuilder("{")
sortedEntries.eachWithIndex { entry, index ->
    // Add key-value pair (e.g., "letter": "a")
    jsonBuilder.append("\"${entry.key}\": \"${entry.value}\"")
    // Add comma if not last entry
    if (index < sortedEntries.size() - 1) {
        jsonBuilder.append(", ")
    }
}
jsonBuilder.append("}")

// 4. Print the result (matches DataWeave's output with duplicate keys)
println(jsonBuilder.toString())


