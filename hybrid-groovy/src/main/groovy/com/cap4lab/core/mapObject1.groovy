package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 16:33 2025/7/11
 * @modified by: 
 */

import groovy.xml.XmlParser
import groovy.xml.MarkupBuilder
import java.text.DecimalFormat

// Read XML resource file
def classLoader = getClass().classLoader
def inputStream = classLoader.getResourceAsStream("core/xmlData.xml")
if (!inputStream) throw new FileNotFoundException("No resource file: core/xmlData.xml")

// Parsing XML
def xmlParser = new XmlParser(false, false)
def payload = xmlParser.parse(inputStream)

// Create a result XML builder
def writer = new StringWriter()
def xml = new MarkupBuilder(writer)
xml.mkp.xmlDeclaration(version: "1.0", encoding: "UTF-8")

// Define a formatter
def formatter = new DecimalFormat("##.00")

// Process the "prices" node
xml.prices {
    payload.children().each { node ->
        def key = node.name()
        def value = node.text().toDouble()

        // Use DecimalFormat for formatting (correct errors)
        def newValue = formatter.format(value + 5)

        // Create an XML node
        "$key"(newValue)
    }
}

// Output formatted XML
println writer.toString()


