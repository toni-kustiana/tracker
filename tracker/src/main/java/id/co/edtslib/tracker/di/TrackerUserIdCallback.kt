package id.co.edtslib.tracker.di

/**
 * Supplies the user id sent in the `user.user_id` field of every tracking event.
 *
 * The tracker does not store the user id: the host app owns it, and this callback is
 * asked each time an event is built, so every event carries whoever is signed in at that
 * moment. Return null when nobody is signed in; the event then carries 0.
 *
 * The callback runs on a background thread: keep it fast and do not touch the UI. If it
 * throws, the event carries 0.
 */
fun interface TrackerUserIdCallback {
    fun getUserId(): Long?
}
