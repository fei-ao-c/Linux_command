package com.example.linuxkaliapp.model

data class KaliTool(
    val name: String,
    val description: String,
    val category: String,
    val usage: String,
    val examples: List<String>,
    val tutorial: String
)
