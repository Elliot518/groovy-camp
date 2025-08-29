package com.cap4lab.core

/**
 * @author: Elliot
 * @description: Demonstrates DataWeave's isEmpty() function in Groovy
 * @date: Created in 12:03 2025/7/25
 * @modified by: Elliot on 2025/8/27
 */

import groovy.json.JsonOutput
import com.cap4lab.common.GCollectionUtils

// Use GCollectionUtils.isEmpty() to check various values
def results = [
        GCollectionUtils.isEmpty([]),          // Check empty list
        GCollectionUtils.isEmpty([1]),         // Check non-empty list
        GCollectionUtils.isEmpty([:]),         // Check empty map
        GCollectionUtils.isEmpty([name: "DataWeave"]), // Check non-empty map
        GCollectionUtils.isEmpty(null)         // Check null value
]

// Print results as JSON array
println JsonOutput.prettyPrint(JsonOutput.toJson(results))

