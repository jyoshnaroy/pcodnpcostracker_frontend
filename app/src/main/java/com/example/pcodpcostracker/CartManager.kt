package com.example.pcodpcostracker

/**
 * Singleton object to manage cart state across the app.
 * Provides methods to add, remove, and query cart items.
 */
object CartManager {
    
    private val cartItems = mutableListOf<CartItem>()
    
    /**
     * Add an item to the cart
     */
    fun addItem(item: CartItem) {
        cartItems.add(item)
    }
    
    /**
     * Add an item to cart using individual parameters
     */
    fun addItem(name: String, category: String, price: String, stockStatus: String = "") {
        cartItems.add(CartItem(name, category, price, stockStatus))
    }
    
    /**
     * Remove an item at a specific position
     */
    fun removeItem(position: Int) {
        if (position >= 0 && position < cartItems.size) {
            cartItems.removeAt(position)
        }
    }
    
    /**
     * Get all items in the cart
     */
    fun getItems(): MutableList<CartItem> {
        return cartItems
    }
    
    /**
     * Get the number of items in the cart
     */
    fun getItemCount(): Int {
        return cartItems.size
    }
    
    /**
     * Calculate total amount of all items
     */
    fun getTotalAmount(): Int {
        var total = 0
        for (item in cartItems) {
            val price = item.price.replace("₹", "").replace(",", "").toIntOrNull() ?: 0
            total += price
        }
        return total
    }
    
    /**
     * Clear all items from the cart
     */
    fun clearCart() {
        cartItems.clear()
    }
    
    /**
     * Check if cart is empty
     */
    fun isEmpty(): Boolean {
        return cartItems.isEmpty()
    }
}
