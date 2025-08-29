package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 17:56 2025/8/20
 * @modified by: 
 */

import groovy.json.JsonOutput

// Calculate absolute values using Groovy's built-in methods
// For integers: Math.abs()
// For decimals: BigDecimal.abs()
def absoluteValues = [
        Math.abs(-2),       // Absolute value of integer -2
        2.5g.abs(),         // Absolute value of decimal 2.5 (using BigDecimal's abs())
        (-3.4g).abs(),      // Absolute value of decimal -3.4
        Math.abs(3)         // Absolute value of integer 3
]

// Convert to pretty-printed JSON array (matches DataWeave output)
String jsonOutput = JsonOutput.prettyPrint(JsonOutput.toJson(absoluteValues))

// Print the result
println(jsonOutput)

