package org.shaydee.shaydeeapi.client

import com.mojang.math.Axis
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.network.chat.Component
import net.neoforged.neoforge.client.gui.widget.ExtendedSlider
import org.apache.commons.lang3.DoubleRange
import org.lwjgl.glfw.GLFW
import org.shaydee.shaydeeapi.helpers.ClientHelpers
import org.shaydee.shaydeeapi.helpers.ClientHelpers.boxMaker
import org.shaydee.shaydeeapi.helpers.ClientHelpers.icon
import org.shaydee.shaydeeapi.helpers.ColourHelpers
import org.shaydee.shaydeeapi.helpers.SoundHelpers
import org.shaydee.shaydeeapi.registry.SoundReg

public class VerticalSlider(
    x: Int,
    y: Int,
    height: Int,
    range: DoubleRange,
    currentValue: Double,
    public val label: Component,
    public val barThickness: Int = 8,
    public val setStepSize: Double = 1.0,
    public val followSliderValue: Boolean = true,
    public val topIsMax: Boolean = true,
    public val labelWidth: Int = 40,
    public val backgroundWidth: Int = 44,
    public val headerColour: Int = ColourHelpers.offWhite,
    public val valueColour: Int = ColourHelpers.offWhite,
    public val showValue: Boolean = true,
    public val boxOutlineColourInt: Int = ColourHelpers.boxColour,
    public val fillColour: Int = ColourHelpers.boxColour,
    public val barColour: Int = ColourHelpers.netheriteBox,
    public val tabSize: Int = 18,
    public val renderBackground: Boolean = true,
    public val playSound: Boolean = true,
    public val isInHitbox: (Double, Double) -> Boolean = { a,b -> false },
    public val onDrag: (Int) -> Unit = {},
    public val onRelease: (Int) -> Unit = {},
) : ExtendedSlider(x, y, 7, height, Component.empty(), Component.empty(), range.minimum, range.maximum, currentValue, setStepSize, 0, true) {

    private val rangeMin = range.minimum
    private val rangeMax = range.maximum

    public var previousValue: Double = 0.0
    public var isHoldingTab: Boolean = false
    public var newTabSize: Int = tabSize
    public val minecraft: Minecraft = Minecraft.getInstance()

    private fun trackFraction(): Double = if (topIsMax) 1.0 - this.value else this.value

    override fun onClick(mouseX: Double, mouseY: Double): Unit = setValueFromMouseY(mouseY)

    override fun onRelease(x: Double, y: Double): Unit = onRelease(valueInt)

    public fun findTabLocation(): Int =
        this.y + (trackFraction() * (this.height - tabSize / 2).toDouble()).toInt() - tabSize / 4

    override fun isMouseOver(mouseX: Double, mouseY: Double): Boolean {
        return super.isMouseOver(mouseX, mouseY) || isInHitbox.invoke(mouseX, mouseY)
    }

    private fun setValueFromMouseY(mouseY: Double) {
        val travel = (this.height - tabSize / 2).toDouble()
        var fraction = ((mouseY - this.y - tabSize / 4) / travel).coerceIn(0.0, 1.0)
        if (topIsMax) fraction = 1.0 - fraction
        setValue(rangeMin + fraction * (rangeMax - rangeMin))
    }

    override fun onDrag(mouseX: Double, mouseY: Double, dragX: Double, dragY: Double) {
        setValueFromMouseY(mouseY)

        if (valueInt != previousValue.toInt()) {
            if(playSound) SoundHelpers.uiSound(SoundReg.SELECT.get(), 0.5F, 0.8F)
            onDrag(valueInt)
            previousValue = valueInt.toDouble()
        }

    }

    override fun keyPressed(keyCode: Int, scanCode: Int, modifiers: Int): Boolean {
        if (keyCode == GLFW.GLFW_KEY_UP || keyCode == GLFW.GLFW_KEY_DOWN) {
            val visualDirection = if (keyCode == GLFW.GLFW_KEY_UP) 1 else -1
            val direction = if (topIsMax) visualDirection else -visualDirection
            setValue((this.getValue() + direction * setStepSize).coerceIn(rangeMin, rangeMax))
            return true
        }
        return super.keyPressed(keyCode, scanCode, modifiers)
    }

    public fun onSelectedTab(mouseX: Int, mouseY: Int) {
        val startY = findTabLocation()
        val inTabHeight = mouseY in startY + 3..(startY + 14)
        val inTabWidth = mouseX in x..x + width
        val isMouseClicked = ClientHelpers.isMousePressed(minecraft, GLFW.GLFW_MOUSE_BUTTON_LEFT)
        if (inTabWidth && inTabHeight && isMouseClicked) {
            isHoldingTab = true
            newTabSize = tabSize + 4
        } else newTabSize = tabSize
    }

    override fun mouseScrolled(
        mouseX: Double,
        mouseY: Double,
        scrollX: Double,
        scrollY: Double,
    ): Boolean {
        if (scrollY == 0.0) return false

        val direction = if (topIsMax) scrollY else -scrollY
        setValue((getValue() + direction * setStepSize).coerceIn(rangeMin, rangeMax))

        if (valueInt != previousValue.toInt()) {
            if(playSound) SoundHelpers.uiSound(SoundReg.SELECT.get(), 0.5F, 0.8F)
            onDrag(valueInt)
            previousValue = valueInt.toDouble()
        }

        onRelease(valueInt)

        return true
    }

    override fun renderWidget(
        guiGraphics: GuiGraphics,
        mouseX: Int,
        mouseY: Int,
        partialTick: Float,
    ) {
        onSelectedTab(mouseX, mouseY)

        if (renderBackground) {
            val boxX = this.x + barThickness / 2 - backgroundWidth / 2
            guiGraphics.boxMaker(boxX, y - 18, backgroundWidth / 2, (height + 22) / 2, boxOutlineColourInt, fillColour)
        }

        val posX = this.x - newTabSize / 2 + barThickness / 2
        val posY = this.y + (trackFraction() * (this.height - newTabSize / 2).toDouble()).toInt() - newTabSize / 4
        val adjustX = if (!isHoldingTab) 17 else 20
        val minecraft = Minecraft.getInstance()

        guiGraphics.boxMaker(x + 2, y, barThickness / 4, height / 2, fillColour = if(isMouseOver(mouseX.toDouble(), mouseY.toDouble())) ColourHelpers.sympathiserOrange else barColour)

        val pose = guiGraphics.pose()
        val centerX = posX + newTabSize / 2f
        val centerY = posY + newTabSize / 2f

        pose.pushPose()
        pose.translate(centerX, centerY, 0f)
        pose.mulPose(Axis.ZP.rotationDegrees(-90F))
        guiGraphics.icon(Icons.SLIDER_BUTTON.icon(), newTabSize, -newTabSize / 2, -newTabSize / 2)
        pose.popPose()

        val labelLeft = this.x + barThickness / 2 - labelWidth / 2
        val labelRight = labelLeft + labelWidth
        renderScrollingString(guiGraphics, minecraft.font, label, labelLeft, this.y - 4, labelRight, this.y - 12, headerColour)

        val textY = if (followSliderValue) posY + newTabSize / 2 - minecraft.font.lineHeight / 2
        else this.y + height / 2 - minecraft.font.lineHeight / 2
        val textX = if (followSliderValue) posX + adjustX else this.x + barThickness + 4

        if(showValue) guiGraphics.drawString(minecraft.font, valueInt.toString(), textX, textY, valueColour)
        isHoldingTab = false
    }
}