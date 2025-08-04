package com.macho.newsdaily

expect class Platform {
    val osName: String
    val osVersion: String
    val deviceModel: String

    fun logInfo()
}