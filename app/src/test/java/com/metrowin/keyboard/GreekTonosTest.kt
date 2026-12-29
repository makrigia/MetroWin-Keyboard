package com.metrowin.keyboard

import com.metrowin.keyboard.engine.GreekTonos
import org.junit.Assert.*
import org.junit.Test

class GreekTonosTest {
    @Test fun tonosGoesOnEveryVowel() {
        val pairs = mapOf(
            'α' to 'ά', 'ε' to 'έ', 'η' to 'ή', 'ι' to 'ί', 'ο' to 'ό', 'υ' to 'ύ', 'ω' to 'ώ',
            'Α' to 'Ά', 'Ε' to 'Έ', 'Η' to 'Ή', 'Ι' to 'Ί', 'Ο' to 'Ό', 'Υ' to 'Ύ', 'Ω' to 'Ώ',
        )
        for ((plain, accented) in pairs) assertEquals(accented, GreekTonos.combine('΄', plain))
    }

    @Test fun dialytikaGoesOnIAndUOnly() {
        assertEquals('ϊ', GreekTonos.combine('΅', 'ι'))
        assertEquals('ϋ', GreekTonos.combine('΅', 'υ'))
        assertEquals('Ϊ', GreekTonos.combine('΅', 'Ι'))
        assertEquals('Ϋ', GreekTonos.combine('΅', 'Υ'))
        assertNull(GreekTonos.combine('΅', 'α'))
        assertEquals('ΐ', GreekTonos.combine('΅', 'ί'))
        assertEquals('ΰ', GreekTonos.combine('΅', 'ύ'))
    }

    @Test fun tonosOnADialytikaLetterGivesBothMarks() {
        assertEquals('ΐ', GreekTonos.combine('΄', 'ϊ'))
        assertEquals('ΰ', GreekTonos.combine('΄', 'ϋ'))
    }

    @Test fun consonantsAndOtherKeysDoNotCombine() {
        assertNull(GreekTonos.combine('΄', 'σ'))
        assertNull(GreekTonos.combine('΄', 'a'))
        assertNull(GreekTonos.combine('x', 'α'))
        assertTrue(GreekTonos.isAccentKey('΄'))
        assertTrue(GreekTonos.isAccentKey('΅'))
        assertFalse(GreekTonos.isAccentKey('α'))
    }
}
