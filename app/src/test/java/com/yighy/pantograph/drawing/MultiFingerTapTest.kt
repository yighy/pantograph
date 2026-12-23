package com.yighy.pantograph.drawing

import androidx.compose.ui.geometry.Offset
import org.junit.Assert.assertEquals
import org.junit.Test

class MultiFingerTapTest {

    private val tap = MultiFingerTap(slopPx = 24f, timeoutMillis = 400L)

    private fun finger(id: Long, x: Float, time: Long, y: Float = 500f, taken: Boolean = false) =
        tap.track(id, Offset(x, y), time, taken)

    @Test
    fun `two fingers down and up are a two-finger tap`() {
        finger(1, 100f, 0); finger(2, 300f, 30)
        finger(1, 104f, 120); finger(2, 298f, 140)
        assertEquals(2, tap.fingers)
    }

    @Test
    fun `three fingers count even if the first lifts before the last lands`() {
        finger(1, 100f, 0); finger(2, 300f, 40); finger(1, 100f, 90); finger(3, 500f, 110)
        finger(2, 300f, 180); finger(3, 500f, 200)
        assertEquals(3, tap.fingers)
    }

    @Test
    fun `a pinch is not a tap, however quick`() {
        finger(1, 100f, 0); finger(2, 300f, 10)
        finger(1, 60f, 80); finger(2, 340f, 80)
        assertEquals(0, tap.fingers)
    }

    @Test
    fun `fingers that strayed and came back are not a tap`() {
        finger(1, 100f, 0); finger(2, 300f, 10)
        finger(1, 160f, 60); finger(1, 100f, 120)
        assertEquals(0, tap.fingers)
    }

    @Test
    fun `fingers resting on the canvas are not a tap`() {
        finger(1, 100f, 0); finger(2, 300f, 10)
        finger(1, 100f, 420); finger(2, 300f, 430)
        assertEquals(0, tap.fingers)
    }

    @Test
    fun `a gesture the system called off is not a tap`() {
        finger(1, 100f, 0); finger(2, 300f, 10); finger(3, 500f, 20)
        finger(1, 100f, 80, taken = true); finger(2, 300f, 80, taken = true); finger(3, 500f, 80, taken = true)
        assertEquals(0, tap.fingers)
    }
}
