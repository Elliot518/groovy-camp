package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 17:58 2025/7/15
 * @modified by: 
 */

import groovy.json.JsonOutput
import groovy.xml.XmlParser

/**
 * Groups teachers by subject and restructures XML data into JSON format
 * Equivalent to the DataWeave script: groupBy2.dwl
 */
def classLoader = getClass().classLoader
def inputStream = classLoader.getResourceAsStream("core/school.xml")
if (!inputStream) {
    throw new RuntimeException("Resource file not found: core/school.xml")
}

// Parse XML payload into a structured Node object
def xmlParser = new XmlParser(false, false)
def payload = xmlParser.parse(inputStream)

// Recursive closure to collect all teacher nodes from nested XML structure
def collectTeachers = null
collectTeachers = { node ->
    def teachers = []
    if (node instanceof Node) {
        if (node.name() == 'teacher') {
            // add node element to teachers list
            teachers << node
        }
        node.children().each { child ->
            teachers += collectTeachers(child)
        }
    }
    return teachers
} as Closure

// Extract all teacher nodes from the XML document
def allTeachers = collectTeachers(payload)

// Group teachers by their subject field
def teachersBySubject = allTeachers.groupBy { it.subject.text() }

// Build JSON structure matching the expected output format
def classrooms = [:]  // Use a map for direct subject-to-teachers mapping

teachersBySubject.each { subject, teachers ->
    // Transform teacher nodes into JSON-compatible maps
    def teacherList = teachers.collect { teacher ->
        [
                name: teacher.name.text(),
                lastName: teacher.lastName.text()
        ]
    }

    // Add entry to classrooms with subject as key
    classrooms[subject] = [
            teachers: teacherList  // Direct array of teachers
    ]
}

// Construct final result with classrooms as the top-level object
def result = [
        classrooms: classrooms
]

// Output formatted JSON string
println JsonOutput.prettyPrint(JsonOutput.toJson(result))

