package dev.fitface.studio.core.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class MessageTranslationsTest {
    @Test
    fun wholeTemplatesReorderArgumentsWithoutChangingTheirContents() {
        val translator = MessageTranslations(
            listOf("Style {0} is not available for {1}", "Image"),
            listOf("{1}不提供样式 {0}", "图片"),
        )
        assertEquals("Image不提供样式 12", translator.translate("Style 12 is not available for Image"))
        assertEquals("图片", translator.translate("Image"))
        assertEquals("My Image project", translator.translate("My Image project"))
        assertEquals("前缀 Style 12 is not available for Image", translator.translate("前缀 Style 12 is not available for Image"))
    }

    @Test
    fun explicitlyNestedMessagesTranslateButTechnicalValuesStayLiteral() {
        val translator = MessageTranslations(
            listOf("Failure: {0}", "Bluetooth is turned off.", "Code {0}"),
            listOf("失败：{0!}", "蓝牙已关闭。", "错误码 {0}"),
        )
        assertEquals("失败：蓝牙已关闭。", translator.translate("Failure: Bluetooth is turned off."))
        assertEquals("错误码 $1\\abc", translator.translate("Code $1\\abc"))
        assertEquals("失败：unknown\n0x7f", translator.translate("Failure: unknown\n0x7f"))
    }

    @Test
    fun englishResourcesPreserveOriginalMessages() {
        val sources = listOf("Sending photo {0} of {1}.", "Ready to send.")
        val translator = MessageTranslations(sources, sources)
        assertEquals("Sending photo 2 of 7.", translator.translate("Sending photo 2 of 7."))
        assertEquals("Ready to send.", translator.translate("Ready to send."))
    }
}
