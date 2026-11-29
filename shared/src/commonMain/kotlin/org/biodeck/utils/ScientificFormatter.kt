/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.utils

/**
 * Formats scientific text, converting raw LaTeX artifacts, chemical notations,
 * and mathematical symbols into pristine, clean Unicode typography.
 */
object ScientificFormatter {

    private val subscriptDigits = mapOf(
        '0' to '₀', '1' to '₁', '2' to '₂', '3' to '₃', '4' to '₄',
        '5' to '₅', '6' to '₆', '7' to '₇', '8' to '₈', '9' to '₉',
        '+' to '₊', '-' to '₋'
    )

    private val superscriptDigits = mapOf(
        '0' to '⁰', '1' to '¹', '2' to '²', '3' to '³', '4' to '⁴',
        '5' to '⁵', '6' to '⁶', '7' to '⁷', '8' to '⁸', '9' to '⁹',
        '+' to '⁺', '-' to '⁻'
    )

    /**
     * Converts raw LaTeX artifacts and scientific notation into clean Unicode typography.
     * Examples:
     * - \text{CO}_2 -> CO₂
     * - \text{H}_2\text{O} -> H₂O
     * - \text{C}_6\text{H}_{12}\text{O}_6 -> C₆H₁₂O₆
     * - \text{ATP} -> ATP
     * - \rightarrow -> →
     * - \approx -> ≈
     */
    fun format(input: String?): String {
        if (input.isNullOrBlank()) return ""
        var text = input

        // 1. Direct replacements for common formulas & LaTeX symbols
        text = text
            .replace("""\text{C}_6\text{H}_{12}\text{O}_6""", "C₆H₁₂O₆")
            .replace("""C_6H_{12}O_6""", "C₆H₁₂O₆")
            .replace("""\text{CO}_2""", "CO₂")
            .replace("""CO_2""", "CO₂")
            .replace("""\text{H}_2\text{O}""", "H₂O")
            .replace("""H_2O""", "H₂O")
            .replace("""\text{O}_2""", "O₂")
            .replace("""O_2""", "O₂")
            .replace("""\text{ATP}""", "ATP")
            .replace("""\text{ADP}""", "ADP")
            .replace("""\text{NADH}""", "NADH")
            .replace("""\text{NAD}^+""", "NAD⁺")
            .replace("""\text{FADH}_2""", "FADH₂")
            .replace("""\text{Pi}""", "Pᵢ")
            .replace("""\text{--}""", "–")
            .replace("""\rightarrow""", "→")
            .replace("""\to""", "→")
            .replace("""\leftarrow""", "←")
            .replace("""\approx""", "≈")
            .replace("""\sim""", "~")
            .replace("""\gg""", "≫")
            .replace("""\ll""", "≪")
            .replace("""\pm""", "±")
            .replace("""\times""", "×")
            .replace("""\cdot""", "·")
            .replace("""\Delta""", "Δ")
            .replace("""\alpha""", "α")
            .replace("""\beta""", "β")
            .replace("""\gamma""", "γ")
            .replace("""\lambda""", "λ")
            .replace("""\mu""", "μ")
            .replace("""\Psi_w""", "Ψ_w")
            .replace("""\Psi_s""", "Ψ_s")
            .replace("""\Psi_p""", "Ψ_p")
            .replace("""\Psi""", "Ψ")
            .replace("""\text{mV}""", "mV")
            .replace("""\text{soil}""", "soil")
            .replace("""\text{root}""", "root")
            .replace("""\text{stem}""", "stem")
            .replace("""\text{leaf}""", "leaf")
            .replace("""\text{atmosphere}""", "atmosphere")

        // 2. Handle \text{...} wrappers
        text = text.replace(Regex("""\\text\{([^}]+)\}""")) { match ->
            match.groupValues[1]
        }

        // 3. Handle subscripts with braces: _{12} -> ₁₂
        text = text.replace(Regex("""_\{([^}]+)\}""")) { match ->
            match.groupValues[1].map { subscriptDigits[it] ?: it }.joinToString("")
        }

        // 4. Handle single-char subscripts: _2 -> ₂
        text = text.replace(Regex("""_([0-9+\-])""")) { match ->
            val char = match.groupValues[1][0]
            (subscriptDigits[char] ?: char).toString()
        }

        // 5. Handle superscripts with braces: ^{2+} -> ²⁺
        text = text.replace(Regex("""\^\{([^}]+)\}""")) { match ->
            match.groupValues[1].map { superscriptDigits[it] ?: it }.joinToString("")
        }

        // 6. Handle single-char superscripts: ^+ -> ⁺
        text = text.replace(Regex("""\^([0-9+\-])""")) { match ->
            val char = match.groupValues[1][0]
            (superscriptDigits[char] ?: char).toString()
        }

        // 7. Clean up any remaining rogue LaTeX slashes before single letters or common math words
        text = text.replace(Regex("""\\([a-zA-Z]+)""")) { match ->
            when (val word = match.groupValues[1]) {
                "approx" -> "≈"
                "cdot" -> "·"
                "times" -> "×"
                else -> word
            }
        }

        return text
    }
}
