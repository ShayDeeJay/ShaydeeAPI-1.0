package org.shaydee.shaydeeapi.client

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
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

public class HorizontalSlider(
    x: Int,
    y: Int,
    width: Int,
    range: DoubleRange,
    currentValue: Double,
    public val label: Component,
    public val tabSize: Int = 18,
    public val onRelease: (Int) -> Unit = {},
    public val onDrag: (Int) -> Unit = {},
) : ExtendedSlider(x, y, width, 6, Component.empty(), Component.empty(), range.minimum, range.maximum, currentValue, 5.0, 0, true) {

    public var previousValue: Double = 0.0
    public var isHoldingTab: Boolean = false
    public var newTabSize: Int = tabSize
    public val minecraft: Minecraft = Minecraft.getInstance()

    public fun findTabLocation(): Int = this.x + (this.value * (this.width - tabSize/2).toDouble()).toInt() - tabSize/4

    override fun onRelease(x: Double, y: Double): Unit = onRelease(valueInt)

    override fun onDrag(mouseX: Double, mouseY: Double, dragX: Double, dragY: Double) {
        if(valueInt != previousValue.toInt()) {
            SoundHelpers.uiSound(SoundReg.SELECT.get(), 0.5F, 0.8F)
            onDrag(valueInt)
            previousValue = valueInt.toDouble()
        }

        super.onDrag(mouseX, mouseY, dragX, dragY)
    }

    override fun renderScrollingString(guiGraphics: GuiGraphics, font: Font, padding: Int, color: Int) {
        val i = this.x + padding
        val j = this.x + this.getWidth() - padding
        renderScrollingString(guiGraphics, font, label, i, this.y - 4, j, this.y + this.getHeight() - 18, color)
    }

    public fun onSelectedTab(mouseX: Int, mouseY: Int) {
        val startX = findTabLocation()
        val inTabWidth = mouseX in startX + 3..(startX + (14))
        val inTabHeight = mouseY in y..y+height
        val isMouseClicked = ClientHelpers.isMousePressed(minecraft, GLFW.GLFW_MOUSE_BUTTON_LEFT)
        if(inTabWidth && inTabHeight && isMouseClicked) {
            isHoldingTab = true
            newTabSize = tabSize + 4
        } else newTabSize = tabSize
    }

    override fun renderWidget(
        guiGraphics: GuiGraphics,
        mouseX: Int,
        mouseY: Int,
        partialTick: Float,
    ) {
        val minecraft = Minecraft.getInstance()
        onSelectedTab(mouseX, mouseY)
        val posY = this.y - newTabSize / 2 + 3
        val posX = this.x + (this.value * (this.width - newTabSize / 2).toDouble()).toInt() - newTabSize / 4
        guiGraphics.boxMaker(x - 8, y - 18, width/2 + 8, 20, fillColour = ColourHelpers.boxColour)

        val adjustY = if (!isHoldingTab) 17 else 20
        val stringX = posX + newTabSize / 2
        val stringY = posY + adjustY

        guiGraphics.drawCenteredString(minecraft.font, valueInt.toString(), stringX, stringY, ColourHelpers.offWhite)
        guiGraphics.boxMaker(x, y + 2, width/2, height/4, fillColour = ColourHelpers.netheriteBox)
        guiGraphics.icon(Icons.SLIDER_BUTTON.icon(), newTabSize, posX, posY)

        this.renderScrollingString(guiGraphics, minecraft.font, 2, ColourHelpers.offWhite)
        isHoldingTab = false
    }

}