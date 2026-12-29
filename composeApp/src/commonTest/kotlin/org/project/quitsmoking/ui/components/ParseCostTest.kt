package org.project.quitsmoking.ui.components

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ParseCostTest {

    @Test
    fun `parseCost accepts a comma or a dot as decimal separator`() {
        assertEquals(0.35, parseCost("0,35"))
        assertEquals(0.35, parseCost("0.35"))
    }

    @Test
    fun `parseCost rejects zero and text that is not a number`() {
        assertNull(parseCost("0"))
        assertNull(parseCost("abc"))
        assertNull(parseCost(""))
    }
}
