package dev.fitface.studio

import android.app.LocaleManager
import android.os.LocaleList
import android.view.View
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Run on Android itself: host-JVM/Robolectric regex accepts syntax that Android ICU rejects. */
@RunWith(AndroidJUnit4::class)
@SdkSuppress(minSdkVersion = 33)
class StartupSmokeTest {
    @Test
    fun homeScreenOpensInChineseAndEnglish() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val context = instrumentation.targetContext
        val localeManager = context.getSystemService(LocaleManager::class.java)
        val previousLocales = localeManager.applicationLocales
        try {
            for ((tag, language, menuLabel) in listOf(
                Triple("zh-Hans-CN", "zh", "更多选项"),
                Triple("en", "en", "More options"),
            )) {
                localeManager.applicationLocales = LocaleList.forLanguageTags(tag)
                instrumentation.waitForIdleSync()
                ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                    // Let initial Compose content, ViewModels and their startup effects run.
                    Thread.sleep(1500)
                    instrumentation.waitForIdleSync()
                    scenario.onActivity { activity ->
                        assertTrue(activity.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED))
                        assertFalse(activity.isFinishing)
                        assertFalse(activity.isDestroyed)
                        assertTrue(activity.findViewById<View>(android.R.id.content).isShown)
                        assertEquals(language, activity.resources.configuration.locales[0].language)
                        assertEquals(menuLabel, activity.getString(dev.fitface.studio.core.ui.R.string.ui_app_menu_a11y))
                    }
                }
            }
        } finally {
            localeManager.applicationLocales = previousLocales
        }
    }
}
