package id.ac.polbeng.akshaandestian.myalarmmanager

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AlarmReceiverTest {

    private lateinit var alarmReceiver: AlarmReceiver

    @Before
    fun setUp() {
        alarmReceiver = AlarmReceiver()
    }

    @Test
    fun testValidDateFormat() {
        assertFalse(alarmReceiver.isDateInvalid("2026-12-14", "yyyy-MM-dd"))
    }

    @Test
    fun testInvalidDateFormat() {
        assertTrue(alarmReceiver.isDateInvalid("Tanggal Alarm", "yyyy-MM-dd"))
        assertTrue(alarmReceiver.isDateInvalid("2026-13-40", "yyyy-MM-dd"))
    }

    @Test
    fun testValidTimeFormat() {
        assertFalse(alarmReceiver.isDateInvalid("08:30", "HH:mm"))
    }

    @Test
    fun testInvalidTimeFormat() {
        assertTrue(alarmReceiver.isDateInvalid("Waktu Alarm", "HH:mm"))
        assertTrue(alarmReceiver.isDateInvalid("25:99", "HH:mm"))
    }
}
