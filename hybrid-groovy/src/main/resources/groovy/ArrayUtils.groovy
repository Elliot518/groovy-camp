package groovy

/**
 * @author: Elliot
 * @description:
 * @date: Created in 14:46 2025/8/12
 * @modified by: 
 */

// resources/groovy/ArrayUtils.groovy
def getArraySizeAsJson(Object[] array) {
    if (array == null) {
        return '{"size": 0}'.toString() // Convert GString to Java String
    }
    def size = array.size()
    // Use String concatenation instead of GString to avoid GStringImpl
    return "{\"size\": " + size + "}" // This returns a pure Java String
}

return this.&getArraySizeAsJson // Expose the function

