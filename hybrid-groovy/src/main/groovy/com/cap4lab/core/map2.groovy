package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 15:42 2025/7/10
 * @modified by: 
 */

import groovy.json.JsonOutput
import groovy.json.JsonSlurper

// Read the resources/core/names.json file (simulating DataWeave's readUrl("classpath://..."))
def classLoader = getClass().getClassLoader()
def resource = classLoader.getResourceAsStream("core/names.json")

if (!resource) {
    throw new RuntimeException("Resource file not found: core/names.json, please check if the path is correct")
}

// Parsing JSON arrays
def jsonSlurper = new JsonSlurper()
def myData = jsonSlurper.parse(resource)

// Perform the same transformation logic as DataWeave: convert the array into an array of objects of { "index": "value" }
def result = myData.withIndex().collect { value, index ->
    [(index.toString()): value]  // equals to DataWeave's { (index) : value }
}

// Output JSON format (equals to DataWeave's output application/json)
println JsonOutput.prettyPrint(JsonOutput.toJson(result))
