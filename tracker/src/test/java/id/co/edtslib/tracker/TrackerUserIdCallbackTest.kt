package id.co.edtslib.tracker

import id.co.edtslib.tracker.di.TrackerUserIdCallback
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class TrackerUserIdCallbackTest {

    @After
    fun reset() {
        Tracker.userIdCallback = null
    }

    @Test
    fun `without a callback the user id is 0`() {
        assertEquals(0L, Tracker.resolveUserId())
    }

    @Test
    fun `the user id comes from the callback`() {
        Tracker.userIdCallback = TrackerUserIdCallback { 7L }

        assertEquals(7L, Tracker.resolveUserId())
    }

    @Test
    fun `the callback is asked again for every event`() {
        var current: Long? = 1L
        Tracker.userIdCallback = TrackerUserIdCallback { current }

        assertEquals(1L, Tracker.resolveUserId())
        current = 2L
        assertEquals(2L, Tracker.resolveUserId())
    }

    @Test
    fun `a null id from the callback is sent as 0`() {
        Tracker.userIdCallback = TrackerUserIdCallback { null }

        assertEquals(0L, Tracker.resolveUserId())
    }

    @Test
    fun `a throwing callback sends 0`() {
        Tracker.userIdCallback = TrackerUserIdCallback { throw IllegalStateException("no session") }

        assertEquals(0L, Tracker.resolveUserId())
    }
}
