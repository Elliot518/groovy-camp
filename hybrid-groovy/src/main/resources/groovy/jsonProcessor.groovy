package groovy

/**
 * @author: Elliot
 * @description:
 * Reads a JSON file and parses it into a list of maps
 * @param jsonFile File object pointing to the JSON file
 * @return List<Map> Parsed JSON data as a list of maps
 * @date: Created in 11:53 2025/8/14
 * @modified by: 
 */

// src/main/resources/groovy/jsonProcessor.groovy
import groovy.json.JsonSlurper

def readJsonFile(File jsonFile) {
    // Use Groovy's built-in JsonSlurper to parse the JSON file
    def jsonSlurper = new JsonSlurper()
    def jsonData = jsonSlurper.parse(jsonFile)

    // Ensure the result is a list (matches expected people structure)
    return jsonData instanceof List ? jsonData : [jsonData]
}

// Expose the function as a closure for Java to call
return this.&readJsonFile

