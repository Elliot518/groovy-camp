package com.cap4lab.core

/**
 * @author: Elliot
 * @description: Demonstrates DataWeave's flatMap and regex matching in Groovy
 * @date: Created in 13:56 2025/7/29
 * @modified by: 
 */

def a = '192.88.99.0/24'
def b = '192.168.0.0/16'
def c = '192.175.48.0/34'

// Define the regular expression pattern (.* matches any character, 4$ means it ends with 4)
def pattern = /.*4$/

// Filter the list to include only strings matching the regex
def result = [a, b, c].findAll { ipRange ->
    (ipRange =~ pattern).matches()  // Check if the entire string matches the pattern
}

// Print the result as JSON
println """[ "${result.join('", "')}" ]"""