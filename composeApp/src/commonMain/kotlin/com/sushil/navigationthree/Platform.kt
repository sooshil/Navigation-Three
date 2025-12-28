package com.sushil.navigationthree

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform