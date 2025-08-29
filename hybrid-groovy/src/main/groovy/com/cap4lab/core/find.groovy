package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 14:03 2025/8/25
 * @modified by: 
 */

import groovy.json.JsonOutput
import com.cap4lab.common.GCollectionUtils

def inputList = ["Bond", "James", "Bond"]

// Use custom encapsulated dataweave-like functions
// Equivalent to DataWeave's ["Bond", "James", "Bond"] find "Bond"
def bondIndices = GCollectionUtils.findAllMatchingIndices(inputList, "Bond")

// Output the result as JSON array (matching DataWeave's output format)
println(JsonOutput.prettyPrint(JsonOutput.toJson(bondIndices)))

