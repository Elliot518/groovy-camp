package com.cap4lab.common

import groovy.json.JsonSlurper

/**
 * @author: Elliot
 * @description:
 * Common JSON file reading utility
 * Provides functionality to read and parse JSON files from classpath
 * @date: Created in 15:29 2025/8/21
 * @modified by: 
 */

class JsonFileReader {

    /**
     * Reads a JSON file from classpath and parses it into a Groovy object (Map or List)
     * @param filePath Path to the JSON file in classpath
     * @return Parsed JSON object (Map or List)
     * @throws RuntimeException If file not found or parsing fails
     */
    static def readJsonFromClasspath(String filePath) {
        // Get class loader
        def classLoader = JsonFileReader.class.classLoader

        // Read file stream
        def inputStream = classLoader.getResourceAsStream(filePath)
        if (!inputStream) {
            throw new RuntimeException("JSON file not found: ${filePath}")
        }

        try {
            // Parse JSON content
            def jsonSlurper = new JsonSlurper()
            return jsonSlurper.parse(inputStream)
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON file: ${filePath}, error: ${e.message}", e)
        } finally {
            // Ensure stream is closed
            inputStream.close()
        }
    }
}
