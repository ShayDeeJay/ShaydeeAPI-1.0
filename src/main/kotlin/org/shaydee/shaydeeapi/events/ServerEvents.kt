package org.shaydee.shaydeeapi.events

import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.event.tick.LevelTickEvent
import net.neoforged.neoforge.event.tick.PlayerTickEvent
import org.shaydee.shaydeeapi.helpers.ColourHelpers
import org.shaydee.shaydeeapi.helpers.ParticleHelpers.moveToParticle
import org.shaydee.shaydeeapi.registry.ShaydeeAPIReg

public class ServerEvents {

    @SubscribeEvent
    public fun onPlayerTick(event: PlayerTickEvent.Post){
        val player = event.entity
        val level = player.level() as? ClientLevel ?: return
        val center = BlockPos.containing(8.0, -60.0, 8.0)

    }

    @SubscribeEvent
    public fun levelTickEvent(tickEvent: LevelTickEvent.Pre?) {
        val level = tickEvent?.level as? ServerLevel ?: return

        val start = BlockPos(8, -61, 8)
        val endRange = BlockPos(8, -57, 4)

//        level.spiralParticle(
//            ShaydeeAPIReg.MAGIC_INFERNO,
//            endRange.center,
//            spiralHeight = 4.0,
//            spiralWidth = 2.0,
//            size = 0.2F,
//            staticSize = true,
//            lifetime = 30,
//            rotationSpeed = 0.2,
//        )

        level.moveToParticle(
            ShaydeeAPIReg.SOFT,
            start.center,
            endRange.center,
            size = 0.2F,
            colour = ColourHelpers.cosmicPurple,
            colourFade = ColourHelpers.sympathiserOrange,
            fadeOut = true,
            staticSize = false,
            lifetime = 120
        )

//        if(level.gameTime % 30 == 0L){
//
//            level.standardParticle(
//                ShaydeeAPIReg.SOFT,
//                endRange.center,
//                size = 0.1F,
//                colour = ColourHelpers.headerColour,
//                colourFade = ColourHelpers.headerColour,
//                fadeOut = true,
//                staticSize = true,
//                lifetime = 30,
//                yOffset = 0.5
//            )
//        }

    }


}