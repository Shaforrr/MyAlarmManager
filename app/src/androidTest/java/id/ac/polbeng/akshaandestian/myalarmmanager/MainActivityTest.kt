package id.ac.polbeng.akshaandestian.myalarmmanager

import android.Manifest
import android.os.Build
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner
import androidx.test.rule.GrantPermissionRule
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4ClassRunner::class)
class MainActivityTest {

    @get:Rule
    val permissionRule: GrantPermissionRule = if (Build.VERSION.SDK_INT >= 33) {
        GrantPermissionRule.grant(Manifest.permission.POST_NOTIFICATIONS)
    } else {
        GrantPermissionRule.grant()
    }

    @Before
    fun setup() {
        ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun assertAlarmViewsDisplayed() {
        onView(withId(R.id.btn_once_date)).check(matches(isDisplayed()))
        onView(withId(R.id.tv_once_date)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_once_time)).check(matches(isDisplayed()))
        onView(withId(R.id.tv_once_time)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_set_once_alarm)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_repeating_time)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_set_repeating_alarm)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_cancel_repeating_alarm)).check(matches(isDisplayed()))
    }

    @Test
    fun assertInputOnceAndRepeatingMessage() {
        val onceMsg = "Sarapan pagi"
        val repeatMsg = "RPL Jaya"

        onView(withId(R.id.edt_once_message)).perform(typeText(onceMsg), closeSoftKeyboard())
        onView(withId(R.id.edt_once_message)).check(matches(withText(onceMsg)))

        onView(withId(R.id.edt_repeating_message)).perform(typeText(repeatMsg), closeSoftKeyboard())
        onView(withId(R.id.edt_repeating_message)).check(matches(withText(repeatMsg)))

        onView(withId(R.id.btn_cancel_repeating_alarm)).perform(click())
    }
}
