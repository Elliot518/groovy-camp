package com.cap4lab.common

/**
 * @author: Elliot
 * @description: Groovy collection utility class with DataWeave-like operations
 * @date: Created in 14:14 2025/8/25
 * @modified by: Elliot on 2025/08/27
 */

class GCollectionUtils {

    /**
     * Finds all indices of elements matching the target value in a list
     * Mimics DataWeave's array find behavior that returns all matching indices
     *
     * @param list The input list to search
     * @param target The value to find in the list
     * @return List of indices where elements match the target (empty list if none found)
     */
    static List<Integer> findAllMatchingIndices(List list, def target) {
        // Handle null or empty list gracefully
        if (!list) {
            return []
        }

        def matchingIndices = []
        list.eachWithIndex { element, index ->
            if (element == target) {
                matchingIndices << index
            }
        }
        return matchingIndices
    }

    /**
     * Mimics DataWeave's isEmpty() function behavior
     * Checks if a value is considered empty based on DataWeave standards
     *
     * @param value The value to check
     * @return true if value is null, empty collection, empty map, or empty string
     */
    static boolean isEmpty(value) {
        if (value == null) {
            return true
        } else if (value instanceof Collection || value instanceof Map) {
            return value.isEmpty()
        } else if (value instanceof CharSequence) {
            return value.length() == 0
        }
        return false // Non-collection/non-map values are never "empty"
    }
}
