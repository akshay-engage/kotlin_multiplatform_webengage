package com.webengage.kmpdemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform