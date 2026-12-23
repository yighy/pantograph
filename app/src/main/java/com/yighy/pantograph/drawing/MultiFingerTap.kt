package com.yighy.pantograph.drawing

import androidx.compose.ui.geometry.Offset

/**
 * Tells a tap made with several fingers from a pinch, which starts the same way.
 *
 * Fed every pointer of a canvas gesture as it goes; [fingers] is asked once they have all lifted.
 * Fingers never land or lift quite together, so what counts is how many took part rather than how
 * many were down at once, and the time runs from the first landing to the last lift.
 *
 * @param slopPx how far a finger may stray from where it landed and still be tapping
 * @param timeoutMillis how long the whole tap may take
 */
class MultiFingerTap(private val slopPx: Float, private val timeoutMillis: Long) {
    private val landings = mutableMapOf<Long, Offset>()
    private var firstTime = 0L
    private var lastTime = 0L
    private var ruledOut = false

    /**
     * One pointer of one event. [taken] is for a pointer something else has claimed, which
     * includes the system calling the gesture off: its own three-finger swipes do that, and what
     * they leave behind must not read as fingers lifting.
     */
    fun track(id: Long, position: Offset, uptimeMillis: Long, taken: Boolean = false) {
        if (landings.isEmpty()) firstTime = uptimeMillis
        lastTime = uptimeMillis
        val landing = landings.getOrPut(id) { position }
        if (taken || (position - landing).getDistance() > slopPx) ruledOut = true
    }

    /** How many fingers tapped, or 0 when it was not a tap. */
    val fingers: Int
        get() = if (ruledOut || lastTime - firstTime > timeoutMillis) 0 else landings.size

    companion object {
        /** Of the system's touch slop: a hand putting several fingers down rolls them a little. */
        const val SLOP_FACTOR = 1.5f
    }
}
