package groovy

/**
 * @author: Elliot
 * @description:
 * @date: Created in 15:24 2025/7/29
 * @modified by: 
 */

// Import necessary classes
import com.cap4lab.model.Person

// Transform each Person object into a Map
people.collect { person ->
    [
            fullName: "${person.name.toUpperCase()}", // Convert name to uppercase
            ageCategory: person.age >= 18 ? "Adult" : "Minor", // Add age category
            location: "${person.city}, Earth" // Enhance city information
    ]
}

