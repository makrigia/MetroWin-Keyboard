package com.metrowin.keyboard.engine

/**
 * The Greek accent keys: ΄ (tonos) and ΅ (dialytika, shift + ΄), and how each combines with the letter next to it.
 * Pure, so it is tested.
 */
object GreekTonos {
    const val TONOS = '΄'
    const val DIALYTIKA = '΅'

    private val tonos = mapOf(
        'α' to 'ά', 'ε' to 'έ', 'η' to 'ή', 'ι' to 'ί', 'ο' to 'ό', 'υ' to 'ύ', 'ω' to 'ώ',
        'Α' to 'Ά', 'Ε' to 'Έ', 'Η' to 'Ή', 'Ι' to 'Ί', 'Ο' to 'Ό', 'Υ' to 'Ύ', 'Ω' to 'Ώ',
        'ϊ' to 'ΐ', 'ϋ' to 'ΰ',
    )
    private val dialytika = mapOf(
        'ι' to 'ϊ', 'υ' to 'ϋ', 'Ι' to 'Ϊ', 'Υ' to 'Ϋ',
        'ί' to 'ΐ', 'ύ' to 'ΰ',
    )

    /** [letter] with the accent [accentKey] (΄ or ΅) applied, or null when the two do not combine. */
    fun combine(accentKey: Char, letter: Char): Char? = when (accentKey) {
        TONOS -> tonos[letter]
        DIALYTIKA -> dialytika[letter]
        else -> null
    }

    fun isAccentKey(c: Char) = c == TONOS || c == DIALYTIKA
}
