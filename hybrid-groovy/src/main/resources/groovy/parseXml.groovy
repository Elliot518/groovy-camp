package groovy

/**
 * @author: Elliot
 * @description:
 * Parses XML input stream and converts it to a list of maps
 * @param xmlStream Input stream containing XML data
 * @return List<Map> where each map represents a book with its properties
 * @date: Created in 17:10 2025/8/12
 * @modified by: 
 */

import groovy.xml.XmlSlurper

def parseXml(InputStream xmlStream) {
    // Use Groovy's built-in XmlSlurper to parse XML content
    def xml = new XmlSlurper().parse(xmlStream)

    // Transform XML elements to a list of maps with type conversion
    return xml.book.collect { book ->
        [
                title: book.title.text(),
                author: book.author.text(),
                year: book.year.text().toInteger(),  // Convert to numeric type
                price: book.price.text().toBigDecimal()  // Preserve decimal precision
        ]
    }
}

// Expose the function as a closure for Java to call
return this.&parseXml
