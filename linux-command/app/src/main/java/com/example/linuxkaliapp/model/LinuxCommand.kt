package com.example.linuxkaliapp.model

data class LinuxCommand(
    val name: String,
    val description: String,
    val syntax: String,
    val example: String,
    val category: String,
    val usage: String = "",
    val examples: List<String> = emptyList(),
    val tutorial: String = ""
)
