package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * @date: Created in 15:37 2025/8/27
 * @modified by: 
 */
import groovy.json.JsonOutput

// Define the input array with objects (matches DataWeave's myArray)
def myArray = [
        [ "name": "Foo", "language": "Java" ],
        [ "name": "Bar", "language": "Scala" ],
        [ "name": "FooBar", "language": "Java" ]
]

// Group the array elements by the "language" property
// Equivalent to DataWeave's myArray groupBy (item) -> item.language
def groupedResult = myArray.groupBy { item ->
    item.language  // Group key: value of the "language" property
}

// Output the grouped result as pretty-printed JSON
println(JsonOutput.prettyPrint(JsonOutput.toJson(groupedResult)))
