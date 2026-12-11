package com.cybertech.healthdate

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
