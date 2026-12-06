package dev.fitface.studio.core.ui

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "zh-rCN")
class ChineseResourcesTest {
    private val resources = ApplicationProvider.getApplicationContext<Context>().resources

    @Test
    fun chineseLocaleResolvesVisibleAndAccessibilityResources() {
        assertEquals("样式 3", resources.getString(R.string.ui_style_label, 3))
        assertEquals("更多选项", resources.getString(R.string.ui_app_menu_a11y))
        assertEquals("关于颜色", resources.getString(R.string.ui_info_about, "颜色"))
        assertEquals("最近↓", resources.getString(R.string.ui_sort_recent_desc))
    }

    @Test
    fun runtimeResourcesResolveStaticParameterizedAndNestedMessages() {
        val sources = resources.getStringArray(R.array.ui_legacy_message_sources).toList()
        val targets = resources.getStringArray(R.array.ui_legacy_messages).toList()
        assertEquals(sources.size, targets.size)
        assertTrue(sources.size >= 500)
        val translator = MessageTranslations(sources, targets)
        assertEquals("正在检查手环设置…", translator.translate("Checking watch setup…"))
        assertEquals("正在发送第 2 张照片，共 7 张。", translator.translate("Sending photo 2 of 7."))
        assertEquals("图层", translator.translate("图层"))
        assertFalse(translator.translate("Ready to send.").contains("Ready"))
        val result = translator.translate(
            "Install request delivered. Check the Fit3, then reconnect it in the companion app. " +
                "Re-enable the plugin if you disabled it.",
        )
        assertTrue(result.contains("请求已送达"))
        assertTrue(result.contains("重新启用"))
        assertFalse(result.contains("Re-enable"))
    }

    @Test
    fun englishFallbackIsAvailableWhenLanguageChanges() {
        val config = android.content.res.Configuration(resources.configuration)
        config.setLocale(java.util.Locale.ENGLISH)
        val context = ApplicationProvider.getApplicationContext<Context>().createConfigurationContext(config)
        assertEquals("More options", context.getString(R.string.ui_app_menu_a11y))
        val translator = MessageTranslations(
            context.resources.getStringArray(R.array.ui_legacy_message_sources).toList(),
            context.resources.getStringArray(R.array.ui_legacy_messages).toList(),
        )
        assertEquals("Ready to send.", translator.translate("Ready to send."))
    }
}
