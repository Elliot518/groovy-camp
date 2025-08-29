package com.cap4lab.core

/**
 * @author: Elliot
 * @description: Demonstrates DataWeave's joinBy() function in Groovy
 * @date: Created in 14:28 2025/7/29
 * @modified by: 
 */

import groovy.json.JsonOutput

def list = ["a", "b", "c"]

// equivalent to DataWeave's joinBy "-"
def hyphenatedString = list.join("-")

// Create the result map and print as JSON (matches DataWeave's output)
def result= [hyphenate: hyphenatedString]
println JsonOutput.prettyPrint(groovy.json.JsonOutput.toJson(result))
