package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 10:10 2025/8/21
 * @modified by: 
 */

import groovy.json.JsonOutput

// Define a helper function to calculate average (mimicking DataWeave's avg())
def avg(List<Number> numbers) {
    if (numbers.isEmpty()) return 0
    return numbers.sum() / numbers.size()
}

def output = [
        a: avg([1, 1000]),
        b: avg([1, 2, 3])
]

// Convert to pretty-printed JSON
String jsonOutput = JsonOutput.prettyPrint(JsonOutput.toJson(output))

// Print the result
println(jsonOutput)


