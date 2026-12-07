package org.shaydee.shaydeeapi.registry

import net.minecraft.core.registries.Registries
import net.minecraft.sounds.SoundEvent
import net.neoforged.neoforge.registries.DeferredHolder
import net.neoforged.neoforge.registries.DeferredRegister
import org.shaydee.shaydeeapi.Helpers
import org.shaydee.shaydeeapi.ShaydeeAPI

public object SoundReg {

    public val SOUND_EVENTS: DeferredRegister<SoundEvent> = DeferredRegister.create(Registries.SOUND_EVENT, ShaydeeAPI.ID)
    public val DASH_EFFECT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("dash_effect")
    public val INCREASE_SCORE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("increase_score")
    public val QUANTUM: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("quantum")
    public val THUD_A: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("thud_1")
    public val THUD_B: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("thud_2")
    public val BLINK_A: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("blink_1")
    public val BLINK_B: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("blink_2")
    public val DASH_EFFECT_INSTANT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("dash_effect_instant")
    public val ORB_CREATE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("orb_create")
    public val ORB_FIRE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("orb_fire")
    public val LOOP: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("loop")
    public val REST: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("rest")
    public val BOSS: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("boss")
    public val ICE_EXPLOSION: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("ice_explosion")
    public val FROST_ABILITY: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("ice_attach")
    public val FROST_AOE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("frost_aoe")
    public val BOLT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("bolt")
    public val TIMER: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("timer")
    public val EXPLOSION: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("explosion")
    public val MAGIC_EXPLOSION: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("magic_explosion")
    public val HEAL: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("heal")
    public val HEAL_EFFECT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("heal_effect")
    public val SELECT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("select")
    public val START_TRIAL: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("start_trial")
    public val END_TRIAL: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("end_trial")
    public val SWORD_THUD: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("sword_thud")
    public val UNLOCK: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("unlock")
    public val TELEPORT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("teleport")
    public val SUSPEND: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("suspend")
    public val UNLOCK_NOTIFICATION: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("unlock_notification")
    public val LEVEL_UP: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("level_up")
    public val REJECT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("reject")
    public val UPGRADE_MODIFIER: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("upgrade_modifier")
    public val INFERNO_ABILITY: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("fire_ability")
    public val IMPACT: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("impact")
    public val ELEMENTAL_BULLET: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("elemental_bullet")
    public val VOID_ABILITY: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("mystic_ability")
    public val SET_ACTIVE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("set_active")
    public val QUEST_COMPLETE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("quest_complete")
    public val VITALITY_ABILITY: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("vitality_ability")
    public val BLOCK: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("block")
    public val CRATE_OPEN: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("crate_open")
    public val LEVITATE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("levitate")
    public val SPELL_SOUND: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("spell_sound")
    public val CAN_OPEN: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("can_open")
    public val RE_ROLL: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("reroll")
    public val LARGE_SWORD: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("large_sword")
    public val SWORD_SWOOSH: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("sword_swoosh")
    public val SUCCESS: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("success")
    public val ALTAR_COMPLETE: DeferredHolder<SoundEvent, SoundEvent> = registerSoundEvent("altar_complete")

    private fun registerSoundEvent(name: String): DeferredHolder<SoundEvent, SoundEvent> =
        SOUND_EVENTS.register(name) { -> SoundEvent.createVariableRangeEvent(Helpers.apiRes(name)) }
    
}