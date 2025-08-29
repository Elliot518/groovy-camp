package groovy

import groovy.xml.XmlSlurper
import groovy.json.JsonBuilder

/**
 * @author: Elliot
 * @description:
 * Full workflow: XML parsing → data transformation → JSON serialization
 * Uses only Groovy's native libraries (no Jackson or JAXB dependencies)
 * Ensures compatibility with ObjectMapper's serialization behavior
 * @param xmlStream InputStream containing XML data
 * @return Pretty-printed JSON string of transformed book data
 * @date: Created in 17:26 2025/8/12
 * @modified by: Elliot 2025/8/14
 */

def processXmlBooksToJson(InputStream xmlStream) {
    // Step 1: Parse XML
    def xml = new XmlSlurper().parse(xmlStream)

    // Step 2: Convert XML to raw books (with strict integer parsing for year)
    def rawBooks = xml.book.collect { book ->
        // Clean year string (remove commas) and parse to Integer
        String yearStr = book.year.text().replaceAll(",", "").trim()
        Integer year = yearStr.isInteger() ? yearStr.toInteger() : 0 // Handle invalid values

        [
                title: book.title.text() as String,
                author: book.author.text() as String,
                year: year, // Ensure this is always an Integer
                price: book.price.text().toBigDecimal()
        ]
    }

    // Step 3: Transform with valid type comparisons
    def transformedBooks = rawBooks.collect { book ->
        [
                title: book.title.toUpperCase() as String,
                author: book.author as String,
                published: "Year ${book.year}".toString(), // Safe string conversion
                priceInfo: [
                        original: book.price,
                        discounted: book.price * 0.9,
                        currency: "USD" as String
                ],
                isNew: book.year >= 2020 // Now compares Integer vs Integer
        ]
    }

    // Step 4: Serialize to JSON
    def jsonBuilder = new JsonBuilder(transformedBooks)
    return jsonBuilder.toPrettyString()
}

return this.&processXmlBooksToJson











