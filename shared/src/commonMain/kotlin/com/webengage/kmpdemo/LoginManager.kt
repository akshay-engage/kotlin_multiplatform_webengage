package com.webengage.kmpdemo

class LoginManager {
    private var isLoggedIn = false
    
    fun login(username: String) {
        // Log login attempt (avoid logging sensitive data in production)
        isLoggedIn = true
    }
    
    fun logout() {
        isLoggedIn = false
    }
    
    fun isUserLoggedIn(): Boolean {
        return isLoggedIn
    }
    
    fun trackEvent(eventName: String) {
        // Track custom events
    }
}