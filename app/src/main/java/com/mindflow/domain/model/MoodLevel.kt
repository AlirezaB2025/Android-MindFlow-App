package com.mindflow.domain.model

enum class MoodLevel(val level: Int, val label: String) {
    Awful(1, "Awful"),
    Sad(2, "Sad"),
    Neutral(3, "Neutral"),
    Good(4, "Good"),
    Happy(5, "Happy");

    companion object {
        fun fromLevel(level: Int): MoodLevel =
            entries.firstOrNull { it.level == level } ?: Neutral
    }
}

