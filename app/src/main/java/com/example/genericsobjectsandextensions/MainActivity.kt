package com.example.genericsobjectsandextensions

data class Question<T>(
    val questionText: String,
    val answer: T,
    val difficulty: String
)

fun main() {

    }