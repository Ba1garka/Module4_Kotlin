package com.example.module6_2

object CategoryMapper {
    fun toDbCategory(code: String): String {
        return when (code.lowercase()) {
            "phy" -> "Physics"
            "che" -> "Chemistry"
            "med" -> "Physiology or Medicine"
            "lit" -> "Literature"
            "pea" -> "Peace"
            "eco" -> "Economics"
            else -> code
        }
    }
}