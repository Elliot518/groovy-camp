package com.cap4lab.core

/**
 * @author: Elliot
 * @description: Iterates over each item in an array and flattens the results
 * @date: Created in 17:49 2025/8/26
 * @modified by: 
 */

import groovy.json.JsonOutput

def nestedList = [[3, 5], [0.9, 5.5]]

// Flatten the nested list using collect() + flatten()
// Equivalent to DataWeave's flatMap (value, index) -> value
def flattenedList = nestedList.collect { innerList ->
    innerList  // Collect each inner list first
}.flatten()  // Then flatten the collected results into a single list

// Output the flattened result as JSON
println(JsonOutput.prettyPrint(JsonOutput.toJson(flattenedList)))
