package com.cap4lab.core

/**
 * @author: Elliot
 * @description:
 * Demonstrates array flattening in Groovy,
 * equivalent to DataWeave's flatten() function
 * @date: Created in 14:04 2025/7/24
 * @modified by: 
 */

def array1 = [1, 2, 3]
def array2 = [4, 5, 6]
def array3 = [7, 8, 9]
def arrayOfArrays = [array1, array2, array3]

// Flatten the array of arrays into a single list
def flattenedArray = arrayOfArrays.flatten()

// Output the result
println "Flattened array: ${flattenedArray}"
