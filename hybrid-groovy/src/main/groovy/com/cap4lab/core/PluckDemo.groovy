package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * Demonstrates DataWeave's 'pluck' operation in Groovy,
 * transforming a JSON object into an array with index-based keys
 * @date: Created in 14:40 2025/7/24
 * @modified by: 
 */

import groovy.json.JsonOutput
import groovy.json.JsonSlurper

def classLoader = getClass().classLoader
def inputStream = classLoader.getResourceAsStream("core/pluck.json")

if (!inputStream) {
    throw new RuntimeException("Resource file not found: core/pluck.json")
}

// Parse JSON payload
def jsonSlurper = new JsonSlurper()
def myData = jsonSlurper.parse(inputStream)

// Replicate DataWeave's 'pluck' with index, key, and value transformation
def result = myData.collectEntries { key, value ->
    def index = myData.keySet().asList().indexOf(key)  // Get index of current key
    [(index): [(value): key]]  // Reformat as { index: { value: key } }
}

// Output as formatted JSON
println JsonOutput.prettyPrint(JsonOutput.toJson(result))

