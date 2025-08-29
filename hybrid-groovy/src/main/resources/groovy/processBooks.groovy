package groovy

/**
 * @author: Elliot
 * @description:
 * @date: Created in 15:56 2025/7/29
 * @modified by: 
 */

// Import necessary classes

// Transform each Book object into a formatted Map
books.collect { book ->
    [
            title: book.title.toUpperCase(),  // Title in uppercase
            author: book.author,
            published: "Year ${book.year}",  // Format year
            priceInfo: [
                    original: book.price,
                    discounted: book.price * 0.9,  // 10% discount
                    currency: "USD"
            ],
            isNew: book.year >= 2020  // Boolean flag for new books
    ]
}

