package com.example.template.screenshots

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.example.template.Greeting
import com.example.template.ui.theme.TemplateTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(
    sdk = [34],
    qualifiers = RobolectricDeviceQualifiers.Pixel5
)
class GreetingScreenshotTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun greeting_default() {
        composeRule.setContent {
            TemplateTheme(dynamicColor = false) {
                Greeting(name = "Android")
            }
        }
        composeRule.onRoot().captureRoboImage()
    }

    @Test
    fun greeting_dark_theme() {
        composeRule.setContent {
            TemplateTheme(darkTheme = true, dynamicColor = false) {
                Greeting(name = "Android")
            }
        }
        composeRule.onRoot().captureRoboImage()
    }
}
